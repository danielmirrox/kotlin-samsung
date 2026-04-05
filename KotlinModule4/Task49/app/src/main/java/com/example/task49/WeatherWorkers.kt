package com.example.task49

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.ServiceInfo
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.*
import kotlinx.coroutines.delay
import kotlin.random.Random

const val KEY_CITY = "city"
const val KEY_REPORT_TEXT = "report"
const val KEY_ERROR = "error"

private const val CHANNEL_ID = "weather_channel"

private fun Context.ensureChannel() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val manager = getSystemService(NotificationManager::class.java)
        manager?.createNotificationChannel(
            NotificationChannel(
                CHANNEL_ID,
                "Weather",
                NotificationManager.IMPORTANCE_LOW
            )
        )
    }
}

private fun Context.notification(text: String, ongoing: Boolean): Notification {
    ensureChannel()
    return NotificationCompat.Builder(this, CHANNEL_ID)
        .setSmallIcon(android.R.drawable.ic_menu_compass)
        .setContentTitle("Погода")
        .setContentText(text)
        .setOngoing(ongoing)
        .setOnlyAlertOnce(true)
        .build()
}

class CityWeatherWorker(
    ctx: Context,
    params: WorkerParameters
) : CoroutineWorker(ctx, params) {

    override suspend fun doWork(): Result = runCatching {
        val city = inputData.getString(KEY_CITY).orEmpty()

        setForeground(createForeground("Загрузка $city"))

        repeat(5) {
            delay(400)
        }

        val temp = Random.nextInt(10, 25)

        Result.success(
            workDataOf("result_$city" to "$city:$temp")
        )

    }.getOrElse {
        Result.failure(workDataOf(KEY_ERROR to "Ошибка города"))
    }

    private fun createForeground(text: String): ForegroundInfo {
        val id = (System.currentTimeMillis() % Int.MAX_VALUE).toInt()
        return ForegroundInfo(
            id,
            applicationContext.notification(text, true),
            ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
        )
    }
}

class WeatherReportWorker(
    ctx: Context,
    params: WorkerParameters
) : CoroutineWorker(ctx, params) {

    private fun parseCityTemp(raw: String): Pair<String, Int>? {
        val parts = raw.split(":")
        if (parts.size != 2) return null
        val city = parts[0]
        val temp = parts[1].toIntOrNull() ?: return null
        return city to temp
    }

    override suspend fun doWork(): Result = runCatching {

        setForeground(
            ForegroundInfo(
                (System.currentTimeMillis() % Int.MAX_VALUE).toInt(),
                applicationContext.notification("Формируем отчёт", true),
                ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC
            )
        )

        delay(800)

        val parsed = inputData.keyValueMap
            .filterKeys { it.startsWith("result_") }
            .values
            .flatMap { value ->
                when (value) {
                    is String -> listOfNotNull(parseCityTemp(value))
                    is Array<*> -> value.mapNotNull { element ->
                        (element as? String)?.let(::parseCityTemp)
                    }
                    else -> emptyList()
                }
            }

        if (parsed.isEmpty()) {
            return Result.failure(workDataOf(KEY_ERROR to "Нет данных по городам"))
        }

        val avg = parsed.map { it.second }.average()

        val report = buildString {
            append("Средняя: ${"%.1f".format(avg)}°C\n")
            append(parsed.joinToString("\n") {
                "${it.first}: ${it.second}°C"
            })
        }

        val manager = applicationContext.getSystemService(NotificationManager::class.java)
        manager?.notify(
            1,
            applicationContext.notification("Отчёт готов", false)
        )

        Result.success(workDataOf(KEY_REPORT_TEXT to report))

    }.getOrElse {
        Result.failure(workDataOf(KEY_ERROR to "Ошибка отчёта"))
    }
}