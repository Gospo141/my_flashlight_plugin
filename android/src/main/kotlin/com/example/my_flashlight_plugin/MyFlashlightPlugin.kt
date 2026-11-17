package com.example.my_flashlight_plugin

import android.content.Context
import android.content.pm.PackageManager
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugin.common.MethodChannel.MethodCallHandler
import io.flutter.plugin.common.MethodChannel.Result

class MyFlashlightPlugin : FlutterPlugin, MethodCallHandler {
    private lateinit var channel: MethodChannel
    private lateinit var context: Context
    private var isOn = false

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        context = binding.applicationContext
        channel = MethodChannel(binding.binaryMessenger, "my_flashlight_plugin")
        channel.setMethodCallHandler(this)
    }

    override fun onMethodCall(call: MethodCall, result: Result) {
        if (call.method == "toggle") {
            toggle(result)
        } else {
            result.notImplemented()
        }
    }

    private fun toggle(result: Result) {
        // 1. Перевіряємо, чи є на пристрої спалах
        val hasFlash = context.packageManager
            .hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH)
        if (!hasFlash) {
            result.error("NO_FLASH", "На цьому пристрої немає спалаху", null)
            return
        }

        try {
            val manager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager

            // 2. Шукаємо камеру, яка має спалах
            val cameraId = manager.cameraIdList.firstOrNull { id ->
                manager.getCameraCharacteristics(id)
                    .get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
            }
            if (cameraId == null) {
                result.error("NO_FLASH", "Камеру зі спалахом не знайдено", null)
                return
            }

            // 3. Перемикаємо ліхтарик
            val newState = !isOn
            manager.setTorchMode(cameraId, newState)
            isOn = newState
            result.success(isOn)
        } catch (e: Exception) {
            // Будь-яка помилка (CameraAccessException, SecurityException...)
            // повертається у Dart як PlatformException, а не валить застосунок
            result.error("FLASH_ERROR", e.message ?: "Не вдалося керувати ліхтариком", null)
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel.setMethodCallHandler(null)
    }
}
