# My Flashlight Plugin

Flutter-плагін лабораторної роботи 7 для перемикання спалаху камери Android.

## API

```dart
import 'package:my_flashlight_plugin/my_flashlight_plugin.dart';

final bool isOn = await MyFlashlightPlugin.toggle();
```

Метод повертає стан ліхтарика після перемикання. Помилки повертаються як
`FlashlightException`. На платформах поза Android і пристроях без спалаху
застосунок отримує зрозуміле повідомлення замість аварійного завершення.

## Підключення з приватного GitHub-репозиторію

```yaml
dependencies:
  my_flashlight_plugin:
    git:
      url: https://github.com/Gospo141/my_flashlight_plugin.git
```

Для приватного репозиторію Git повинен бути авторизований у GitHub.
У застосунку Android додайте дозвіл `android.permission.CAMERA`.

## Перевірка example

```text
cd example
flutter pub get
flutter run
```

Для фізичної перевірки світіння потрібен Android-пристрій зі спалахом.
На емуляторі перевіряється доступність спалаху та обробка його відсутності.
