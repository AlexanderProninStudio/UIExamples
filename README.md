# UIExamples

Учебный комплект: два Android-проекта для сравнения подходов к UI и архитектуре.

## Что демонстрирует
- `findViewById` — как выглядел код раньше (явные вызовы findViewById).
- `ViewBinding` — типобезопасный доступ к view без кастов.
- `Jetpack Compose` — декларативный UI.
- `Clean Architecture` —  это разделение программы на слои, где каждый отвечает только за свою задачу, а изменения или замены одной части не влияют на остальные.

### Cлайды
![Слайд 1](img/UIExamplesPresentation1.png)
![Слайд 2](img/UIExamplesPresentation2.png)
![Слайд 3](img/UIExamplesPresentation3.png)
![Слайд 4](img/UIExamplesPresentation4.png)
![Слайд 5](img/UIExamplesPresentation5.png)
![Слайд 6](img/UIExamplesPresentation6.png)
![Слайд 7](img/UIExamplesPresentation7.png)
![Слайд 8](img/UIExamplesPresentation8.png)

## Структура
UIExamples/
 ├─ SimpleApp/    # простой проект: логика в Activity (findViewById, ViewBinding, Compose)
 ├─ CleanApp/     # проект по Clean Architecture: domain, data, presentation
 ├─ img/
 ├─ README.md
 └─ LICENSE

## Как открыть в Android Studio 
1. Скачайте и распакуйте архив `UIExamples.zip`.
2. В Android Studio выберите **Open** и укажите папку `SimpleApp` или `CleanApp`.
3. Если Android Studio спросит об обновлении Gradle или плагинов — согласитесь. Рекомендуемая версия Android Studio: Narwhal 2025.1.3.
4. В `SimpleApp` откройте `app/src/main/kotlin/ru/alexpronin/simpleapp` и посмотрите `MainActivity.kt`, `SecondActivity.kt`, `ThirdActivity.kt`.
5. В `CleanApp` откройте `app/src/main/kotlin/ru/alexpronin/cleanapp` и посмотрите слои `domain`, `data`, `presentation`.
6. Запустите приложение на эмуляторе или устройстве: `MainActivity` в каждом проекте — точка входа.
   (В верхнем меню Android Studio, рядом с кнопкой "Run", выберите, какой модуль запускать: simpleapp или cleanapp.)

## Лицензия

Проект распространяется по лицензии MIT. См. файл [LICENSE](LICENSE) для подробностей.

> Обратите внимание: только оригинальный текст лицензии на английском языке имеет юридическую силу. Русские переводы можно найти на официальных сайтах, однако они предоставляются исключительно для ознакомления.

---

Проект разработан Александром Прониным в образовательных целях, для использования на занятиях по мобильной разработке.
