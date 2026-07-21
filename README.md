# тапок

Простая заглушка будущего социального приложения в стиле Pinterest.

## Что есть

- Лента контента в виде красивой staggered-сетки (как Pinterest)
- 50 тестовых карточек с фото (загружаются через Coil, поддерживает WebP)
- Прозрачный заголовок с названием **тапок** по центру
- Кнопка поиска справа
- Лёгкий вертикальный fade-градиент сверху (как в галерее)
- Edge-to-edge, адаптивная сетка

## Технологии

- Kotlin
- Jetpack Compose + Material 3
- Coil (для картинок)
- LazyVerticalStaggeredGrid

## Как собрать локально

1. Открой проект в Android Studio (Ladybug / Meerkat или новее)
2. Android Studio сам подтянет Gradle Wrapper при необходимости
3. Run → Run 'app'

Или из терминала (если есть wrapper):

```bash
./gradlew assembleDebug
```

## GitHub Actions

При пуше в `main`/`master` (или вручную) автоматически собирается **Release APK**.

Готовый APK появляется во вкладке **Actions → Artifacts** как `tapok-release-apk`.

Release подписан debug-ключом (чтобы сборка проходила без секретов). Для настоящего продакшена добавь свой keystore в Secrets.

## Структура

```
app/
  src/main/java/com/tapok/app/
    MainActivity.kt          ← весь UI ленты
    ui/theme/                ← тема
```

В будущем: профили, лайки, загрузка фото, авторизация и т.д.
