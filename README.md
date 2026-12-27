# UI-тесты The Internet и Wikipedia

Java 17 · Maven · TestNG · Selenium WebDriver · Appium

Проект проверяет [The Internet](https://the-internet.herokuapp.com/) и официальное приложение Wikipedia для Android. Веб-тесты работают отдельно от Appium. Для всех сценариев используются явные ожидания и Page Object.

## Результаты проверки

| Набор | Окружение | Результат |
| --- | --- | --- |
| Web | Linux x86_64, OpenJDK 21, Maven 3.9.9, Chrome for Testing Headless Shell и ChromeDriver 131.0.6778.204 | Два успешных прогона по 8 проверок. [HTML-отчёт TestNG](reports/web.html) |
| Android | Appium 2.19.0, UiAutomator2 4.2.3 | На эмуляторе Android 14 прошли 5 из 5 проверок за 96,43 с. Ошибок и пропусков нет. |
| GitHub Actions | Ubuntu, Chrome и отдельный эмулятор Android 14 | [Запуск 65d2026](https://github.com/OboVladislav/Selenium-and-Appium-UI-tests/actions/runs/52147945042) завершил веб-тесты и мобильные тесты успешно. При остановке эмулятора задание Android превысило лимит времени. В обновлённом workflow загрузка отчёта выполняется до остановки. |

Для просмотра примера откройте reports/web.html в браузере после скачивания проекта. При каждом запуске Maven создаёт новый отчёт в target/surefire-reports/index.html и XML-файлы в том же каталоге.

## Покрытие

| Набор | Действие | Ожидаемый результат |
| --- | --- | --- |
| Web | Перейти по ссылке Checkboxes | Совпадают путь и заголовок |
| Web | Отметить первый флажок | Второй остаётся отмеченным |
| Web | Выбрать значения 1 и 2 через DataProvider | Выбраны Option 1 и Option 2 соответственно |
| Web | Добавить две кнопки и удалить одну | Осталась одна кнопка |
| Web | Запустить динамическую загрузку | Появляется Hello World! |
| Web | Ввести текст в JS Prompt | Отображается введённый текст |
| Web | Отменить JS Confirm | На странице отображается You clicked: Cancel |
| Android | Пропустить знакомство и перейти в поиск | На чистом устройстве виден экран пустой истории |
| Android | Найти Paris и London через DataProvider | В выдаче есть точный заголовок каждой статьи |
| Android | Очистить поиск London | Запрос и результаты исчезли |
| Android | Открыть Paris из выдачи | В WebView виден заголовок Paris |

## Запуск в GitHub Actions

При push в репозиторий запускаются два независимых задания. В разделе Actions → UI tests можно повторить запуск через Run workflow. Веб-задание использует Chrome. Мобильное создаёт Pixel 6 с Android 14 (API 34, Google APIs, x86_64), устанавливает APK с проверкой SHA-256, запускает Appium и Maven. Отчёты web-report и android-report доступны в Artifacts конкретного запуска. Если Android не стартует, проверьте шаг установки APK и target/appium.log.

Для публикации из распакованного архива на Windows нужны [Git](https://git-scm.com/download/win) и [GitHub CLI](https://cli.github.com/). Если хотите создать **публичный** репозиторий selenium-wikipedia-ui-tests, откройте PowerShell в каталоге с pom.xml и выполните один раз:

```powershell
.\scripts\publish.cmd
```

Скрипт предложит войти в GitHub, если требуется, настроит Git в папке проекта, создаст коммит и отправит его в новый репозиторий. Для загрузки workflow нужна авторизация с правом workflow. Если хотите ограничить доступ, создайте приватный репозиторий вручную и предоставьте доступ проверяющему.

## Локальный запуск веб-тестов

Установите JDK 17 или 21, Maven 3.9+ и Google Chrome. Проверьте версии через java -version и mvn -version. При первом запуске нужен интернет для загрузки зависимостей и ChromeDriver через Selenium Manager. Команды выполняются из корня проекта.

```powershell
mvn test
mvn test "-Dheadless=false"
```

Первая команда выполняет 8 проверок без окна браузера. Вторая повторяет их с видимым окном.

## Локальный запуск Android

Используйте отдельный тестовый эмулятор. **Перед каждым тестом Appium сбрасывает данные Wikipedia**, включая локальные списки и настройки. Не используйте устройство с личными данными.

1. Установите JDK и Maven, Node.js 22 с npm и Android Studio. Через SDK Manager добавьте Platform Tools, Build Tools, Emulator и образ Google APIs API 34 x86_64. Укажите JAVA_HOME и ANDROID_HOME, добавьте %ANDROID_HOME%\platform-tools в PATH.
2. В Device Manager создайте Pixel 6 с этим образом. Запустите его, выберите English (United States), разблокируйте экран и проверьте интернет. Команда adb devices должна показать emulator-5554 со статусом device.
3. В PowerShell установите сервер и драйвер один раз. Скачайте [официальный APK](https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk) и запустите сервер следующими командами.

```powershell
npm.cmd install -g appium@2.19.0
appium.cmd driver install uiautomator2@4.2.3
appium.cmd driver doctor uiautomator2
$url = "https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-2.7.50515-r-2024-12-17.apk"
Invoke-WebRequest $url -OutFile wikipedia.apk
if ((Get-FileHash wikipedia.apk).Hash -ne "7af18c3c27956d1833294597bb605a8fbe922d83447131f7820944778f8dd917") { throw "APK checksum mismatch" }
adb -s emulator-5554 install -r -g wikipedia.apk
appium.cmd --address 127.0.0.1
```

4. Оставьте сервер запущенным. Во втором окне PowerShell откройте каталог с pom.xml и выберите нужную команду.

```powershell
mvn test "-Dgroups=mobile"
mvn test "-Dgroups=web,mobile"
```

Первая запускает 5 мобильных проверок, вторая — все 13. После завершения остановите сервер сочетанием Ctrl+C.

## Настройки и структура

Параметры передаются через Maven, например `mvn test "-Dgroups=mobile" "-Dudid=emulator-5556" "-Dtimeout=45"`. При смене устройства замените серийный номер и в команде adb install.

| Свойство | По умолчанию | Назначение |
| --- | --- | --- |
| groups | web | Группа TestNG |
| timeout | 30 | Ожидание элемента в секундах |
| baseUrl | https://the-internet.herokuapp.com | Адрес без завершающего слеша |
| headless | true | Запуск Chrome без окна |
| chrome.binary | определяется автоматически | Путь к исполняемому файлу Chrome |
| udid | emulator-5554 | Серийный номер из adb devices |
| appiumUrl | http://127.0.0.1:4723 | Адрес Appium 2 |

В src/test/java/qa общий класс Page содержит явные ожидания. В pages/web и pages/mobile находятся локаторы и действия, в tests/web и tests/mobile — проверки, наборы данных и управление сессиями. Версии библиотек зафиксированы в pom.xml. Сценарии зависят от доступности внешних сайтов и разметки выбранной версии APK.
