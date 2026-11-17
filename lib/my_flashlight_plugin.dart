import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

// Помилка плагіна з повідомленням, яке можна показати користувачу
class FlashlightException implements Exception {
  final String message;

  const FlashlightException(this.message);

  @override
  String toString() => message;
}

// Публічний API плагіна. Увесь код MethodChannel схований тут.
class MyFlashlightPlugin {
  static const MethodChannel _channel = MethodChannel('my_flashlight_plugin');

  // Перемикає ліхтарик. Повертає true, якщо ліхтарик тепер увімкнено.
  static Future<bool> toggle() async {
    // Graceful degradation: лише Android
    if (kIsWeb || defaultTargetPlatform != TargetPlatform.android) {
      throw const FlashlightException(
        'Ліхтарик підтримується лише на Android',
      );
    }
    try {
      final isOn = await _channel.invokeMethod<bool>('toggle');
      return isOn ?? false;
    } on PlatformException catch (e) {
      throw FlashlightException(e.message ?? 'Помилка ліхтарика');
    } on MissingPluginException {
      throw const FlashlightException('Плагін недоступний на цій платформі');
    }
  }
}
