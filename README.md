# PiLib

[![Paper](https://img.shields.io/badge/Paper-26.2-2f6fb3?style=flat-square)](https://papermc.io/)
![Minecraft](https://img.shields.io/badge/Minecraft-26.2-3fa34d?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-orange?style=flat-square)
![Version](https://img.shields.io/badge/version-1.3.0-blue?style=flat-square)

Общая библиотека Pi-плагинов: логирование, работа с конфигами, базами данных, предметами, правами, текстом, таймерами и метриками. Загружается первой (`load: STARTUP`) и нужна всем остальным плагинам Pi-серии.

[Скачать последний релиз](https://github.com/InkVortexOff/PiLib/releases/latest) · [Все релизы](https://github.com/InkVortexOff/PiLib/releases) · [Сообщить о проблеме](https://github.com/InkVortexOff/PiLib/issues)

## Возможности

- **Плагин-загрузчик** — `PiLibPlugin` с `load: STARTUP`, служит фундаментом для остальных Pi-плагинов.
- **Логирование** — единый формат сообщений через `PiLogger`.
- **Конфигурация** — удобное чтение и перезагрузка `Config`.
- **База данных** — утилиты SQLite через `Db`.
- **Предметы и права** — `Items`, `Perms`, `Places`.
- **Текст и цвета** — `Text` для MiniMessage/цветовых кодов.
- **Асинхронность и таймеры** — `Async`, `Timer`.
- **Метрики** — `Metrics` для сбора статистики.

## Установка

1. Скачайте `pi-lib-1.3.0.jar` со страницы релизов.
2. Положите jar в папку `plugins/` сервера Paper — рядом с остальными Pi-плагинами.
3. Установите Pi-плагины: они зависят от PiLib.

## Сборка из исходников

```bash
mvn clean package
```

Готовый jar появится в `target/pi-lib-1.3.0.jar`.

Для использования в своём плагине добавьте зависимость:

```xml
<dependency>
  <groupId>pi6.f1xal</groupId>
  <artifactId>pi-lib</artifactId>
  <version>1.3.0</version>
  <scope>provided</scope>
</dependency>
```

## Автор

Разработано студией **InkVortexOff** — автор **f1xal**.

## Лицензия

MIT — см. файл [LICENSE](LICENSE).
