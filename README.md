# тапок

Заглушка будущей социальной сети в стиле Pinterest.

## v1.1 — что изменилось

- **iOS-style elastic overscroll** (взято из Letify) — убрана стандартная Android-растяжка/glow
- Фото **разных размеров** (высоты 160–420 dp) → настоящая masonry-сетка
- Coil: `size()` + placeholder-цвет + crossfade 300 мс → меньше лагов при скролле
- **Релизный keystore** (`app/tapok-release.jks`) — CI собирает подписанный APK
- Концепты дизайна сетки: `_design/grid-concepts.html` (4 варианта)

## Стек

- Kotlin + Jetpack Compose + Material 3
- Coil (WebP-friendly)
- LazyVerticalStaggeredGrid (Adaptive)
- ElasticOverscroll (custom NestedScroll)

## GitHub Actions

Пуш в `main`/`master` → signed Release APK + GitHub Release.

Артефакт: `tapok-release-apk`

## Локально

Открой в Android Studio → Run.
Или:

```bash
./gradlew :app:assembleRelease
```

APK: `app/build/outputs/apk/release/app-release.apk`
