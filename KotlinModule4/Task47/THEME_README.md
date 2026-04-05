# Темная тема приложения Task47

## Описание

Приложение полностью поддерживает темную тему с автоматическим переключением в зависимости от темы системы.

## Особенности

✅ **Автоматическое переключение** - Приложение автоматически следит за системной темой и переключается между светлой и темной темой

✅ **Dynamic Color (Android 12+)** - На Android 12 и выше используются динамические цвета из системы (Material You)

✅ **Полная поддержка** - Обе темы применяются к всем компонентам приложения

✅ **Compose и XML поддержка** - Темы работают как для Compose UI, так и для традиционных XML layouts

## Структура файлов

### Светлая тема (values/)
- `app/src/main/res/values/colors.xml` - определение цветов светлой темы
- `app/src/main/res/values/themes.xml` - стили для XML layouts в светлой теме

### Темная тема (values-night/)
- `app/src/main/res/values-night/colors.xml` - определение цветов темной темы
- `app/src/main/res/values-night/themes.xml` - стили для XML layouts в темной теме

### Compose компоненты (ui/theme/)
- `Color.kt` - определение всех цветов для обеих тем
- `Theme.kt` - определение цветовых схем (Material 3)
- `Type.kt` - отступы и типография
- `ThemeUtils.kt` - утилиты для управления темой

## Как это работает

### Автоматическое переключение
```kotlin
// В MainActivity.kt
Task47Theme {  // Автоматически выбирает светлую или темную тему
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        // ваш контент
    }
}
```

### Параметр darkTheme
```kotlin
// Принудительно установить темную тему (игнорирует системную тему)
Task47Theme(darkTheme = true) {
    // ваш контент
}

// Проверить, использовать ли темную тему
Task47Theme(darkTheme = isSystemInDarkTheme()) {
    // ваш контент
}
```

### Параметр dynamicColor
- По умолчанию включен для Android 12+ (Material You)
- Отключается на более старых версиях автоматически

## Цветовая палитра

### Светлая тема
- Primary: #FF6650a4 (фиолетовый)
- Secondary: #FF625b71 (серо-фиолетовый)
- Tertiary: #FF7D5260 (розовый)
- Background: #FFFBFE (почти белый)
- Surface: #FFFBFE

### Темная тема
- Primary: #FFD0BCFF (светло-фиолетовый)
- Secondary: #FFCCC2DC (светло-серо-фиолетовый)
- Tertiary: #FFEFB8C8 (светло-розовый)
- Background: #FF1C1B1F (темно-серый)
- Surface: #FF1C1B1F

## Как использовать цвета в UI

### Compose компоненты
```kotlin
import androidx.compose.material3.MaterialTheme

Text(
    text = "Hello",
    color = MaterialTheme.colorScheme.primary  // будет зависеть от темы
)

Surface(
    color = MaterialTheme.colorScheme.surface,
    modifier = Modifier.fillMaxSize()
) {
    // контент
}
```

### XML layouts
```xml
<!-- android будет автоматически использовать values-night версию если включена темная тема -->
<TextView
    android:textColor="@color/on_background"
    android:background="@color/background" />
```

## Как добавить свои цвета

1. Добавьте цвет в `values/colors.xml`:
```xml
<color name="my_custom_color">#FF123456</color>
```

2. Добавьте тот же цвет в `values-night/colors.xml` с подходящим вариантом для темной темы:
```xml
<color name="my_custom_color">#FFABCDEF</color>
```

3. Для Compose kompонентов добавьте цвет в `Color.kt`:
```kotlin
val MyCustomColor = Color(0xFF123456)
val MyCustomColorDark = Color(0xFFABCDEF)
```

## Предпросмотры (Preview)

Для проверки обеих тем в Android Studio Preview:

```kotlin
@Preview(name = "Light Theme", showBackground = true)
@Composable
fun MyScreenLightPreview() {
    Task47Theme(darkTheme = false) {
        MyScreen()
    }
}

@Preview(name = "Dark Theme", showBackground = true)
@Composable
fun MyScreenDarkPreview() {
    Task47Theme(darkTheme = true) {
        MyScreen()
    }
}
```

## Тестирование темы

1. Откройте Settings → Display → Theme на Android устройстве/эмуляторе
2. Изберите Light, Dark или System default
3. При выборе System приложение автоматически переключится на темную/светлую тему в зависимости от системной темы

## Поддержка версий Android

- **Android 5.0+** - Базовая поддержка светлой и темной темы
- **Android 12+** - Dynamic Color (Material You) с цветами из системы

## Все файлы которые были изменены/созданы

- ✅ `app/src/main/java/com/example/task47/ui/theme/Color.kt` - расширен с темными цветами
- ✅ `app/src/main/java/com/example/task47/ui/theme/Theme.kt` - обновлена цветовая схема
- ✅ `app/src/main/java/com/example/task47/ui/theme/ThemeUtils.kt` - создана с утилитами для темы
- ✅ `app/src/main/res/values/colors.xml` - обновлена для светлой темы
- ✅ `app/src/main/res/values/themes.xml` - обновлена для светлой темы
- ✅ `app/src/main/res/values-night/` - создана директория
- ✅ `app/src/main/res/values-night/colors.xml` - создана для темной темы
- ✅ `app/src/main/res/values-night/themes.xml` - создана для темной темы
