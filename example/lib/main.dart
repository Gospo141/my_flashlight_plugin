import 'package:flutter/material.dart';
import 'package:my_flashlight_plugin/my_flashlight_plugin.dart';

void main() => runApp(const MyApp());

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(home: ExampleScreen());
  }
}

class ExampleScreen extends StatefulWidget {
  const ExampleScreen({super.key});

  @override
  State<ExampleScreen> createState() => _ExampleScreenState();
}

class _ExampleScreenState extends State<ExampleScreen> {
  String _status = 'Натисніть кнопку';

  Future<void> _toggle() async {
    try {
      final isOn = await MyFlashlightPlugin.toggle();
      setState(() => _status = isOn ? 'Ліхтарик увімкнено' : 'Ліхтарик вимкнено');
    } on FlashlightException catch (e) {
      setState(() => _status = 'Помилка: ${e.message}');
    }
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(title: const Text('Flashlight plugin example')),
      body: Center(
        child: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            Text(_status),
            const SizedBox(height: 16),
            ElevatedButton(onPressed: _toggle, child: const Text('Toggle')),
          ],
        ),
      ),
    );
  }
}
