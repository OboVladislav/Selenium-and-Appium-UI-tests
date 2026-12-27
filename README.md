# UI-тесты The Internet и Wikipedia

Проект содержит 13 автоматизированных проверок на Java и TestNG. Для сайта используется Selenium WebDriver, для Android — Appium с драйвером UiAutomator2.

| Что тестируем | Сценарии | Проверено |
| --- | --- | --- |
| [The Internet](https://the-internet.herokuapp.com/) | Переход по ссылке, флажки, выпадающий список, добавление и удаление кнопок, динамическая загрузка, диалоговые окна | Chrome 131 на Linux, 8 из 8 |
| Wikipedia для Android | Пустая история, поиск Paris и London, очистка поиска, открытие статьи и проверка заголовка | Эмулятор Pixel 6, Android 14, 5 из 5 |

## Быстрый запуск через GitHub Actions

Откройте [Actions → UI tests](https://github.com/OboVladislav/Selenium-and-Appium-UI-tests/actions/workflows/ui.yml) и нажмите **Run workflow**. Оба набора также запускаются при каждом push. GitHub автоматически настраивает браузер и эмулятор.

## Локальный запуск

Понадобятся JDK 17 или 21, Maven 3.9+ и интернет. Команды для PowerShell выполняйте из папки с `pom.xml`.

### Веб-тесты

Установите Google Chrome и выполните `mvn test`. Selenium Manager подберёт драйвер автоматически. Чтобы видеть окно браузера, используйте `mvn test "-Dheadless=false"`.

### Android

**Используйте отдельный эмулятор.** Перед каждой проверкой Appium сбрасывает данные Wikipedia.

1. Установите Node.js 22 с npm и Android Studio. В SDK Manager установите Platform Tools, Build Tools и Android Emulator. Задайте `JAVA_HOME` и `ANDROID_HOME`, добавьте `%ANDROID_HOME%\platform-tools` в `PATH`.
2. В Device Manager создайте и запустите Pixel 6 с образом Android 14 (API 34, Google APIs, x86_64). Выберите English (United States). Проверьте подключение командой `adb devices`.
3. Скачайте [официальный APK Wikipedia](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk) в папку проекта под именем `wikipedia.apk`. При первой настройке выполните команды ниже.

```powershell
npm.cmd install -g appium@2.19.0
appium.cmd driver install uiautomator2@4.2.3
adb -s emulator-5554 install -r -g wikipedia.apk
```

Запустите сервер командой `appium.cmd --address 127.0.0.1`. Во втором окне PowerShell запустите мобильные тесты.

```powershell
mvn test "-Dgroups=mobile"
```

Для всех 13 проверок используйте `mvn test "-Dgroups=web,mobile"`.

## Параметры запуска

Если `adb devices` показывает другой номер, замените его в команде установки APK и передайте через `-Dudid`. Параметр `-Dtimeout` задаёт время ожидания элемента в секундах. По умолчанию оно равно 30.

```powershell
mvn test "-Dgroups=mobile" "-Dudid=emulator-5556" "-Dtimeout=45"
```

## Структура проекта

- `src/test/java/qa/pages` — локаторы и действия на страницах сайта и экранах приложения (Page Object).
- `src/test/java/qa/tests` — тесты, наборы данных и управление драйверами.
- `pom.xml` — зависимости и настройки Maven.

## Отчёты

- Локально откройте `target/surefire-reports/index.html`. В репозитории есть [пример веб-отчёта](reports/web.html).
- В GitHub Actions откройте нужный запуск и скачайте `web-report` и `android-report` из раздела **Artifacts**.
