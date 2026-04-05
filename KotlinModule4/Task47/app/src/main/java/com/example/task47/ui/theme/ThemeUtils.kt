package com.example.task47.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

/**
 * Enum для управления темой приложения:
 * - SYSTEM: автоматическое следование системной теме
 * - LIGHT: принудительно светлая тема
 * - DARK: принудительно темная тема
 */
enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

/**
 * Composable функция для определения, использовать ли тёмную тему
 */
@Composable
fun shouldUseDarkTheme(themeMode: ThemeMode): Boolean {
    return when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
}

/**
 * Комментарии к реализованной теме:
 * 
 * 1. Автоматическое переключение темы:
 *    - используется funkcja isSystemInDarkTheme() которая проверяет тему системы
 *    - приложение автоматически переключается между светлой и темной темой
 * 
 * 2. Dynamic Color (Android 12+):
 *    - на Android 12 и выше, если утройство поддерживает Material You (динамические цвета),
 *      приложение будет использовать цвета из системной темы устройства
 *    - это управляется параметром dynamicColor в Task47Theme функции
 * 
 * 3. Местоположение цветов:
 *    - Color.kt - определение всех цветов для обеих тем
 *    - Theme.kt - определение цветовых схем (LightColorScheme и DarkColorScheme)
 *    - values/colors.xml - цвета для светлой темы (XML ресурсы)
 *    - values-night/colors.xml - цвета для темной темы (XML ресурсы)
 * 
 * 4. Использование темы в UI:
 *    - для Compose компонентов используйте MaterialTheme.colorScheme
 *    - для текста используйте MaterialTheme.typography
 *    - для XML layouts используйте цвета из res/values/colors.xml (автоматически переключатся на values-night)
 * 
 * 5. Предпросмотры (Preview):
 *    - используйте @Preview с обёрткой Task47Theme для превью обеих тем
 *    
 * Пример использования в Preview:
 *    @Preview
 *    @Composable
 *    fun MyScreenPreview() {
 *        Task47Theme(darkTheme = true) {  // force dark theme for preview
 *            MyScreen()
 *        }
 *    }
 */
