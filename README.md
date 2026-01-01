# Hardware Info Android App

Eine einfache Android-App (APK), die Geräteeigenschaften, Speicher, Sensoren, Display-Daten und den Batteriestand ausliest und in einer scrollbaren Ansicht anzeigt.

## Projektstruktur
- `app/src/main/java/com/example/hardwareinfo/MainActivity.kt`: Liest Hardware-, Speicher-, Sensor- und Batteriedaten aus und zeigt sie an.
- `app/src/main/res/layout/activity_main.xml`: Enthält das UI-Layout mit einer einzelnen TextView in einer ScrollView.
- `app/build.gradle.kts`: Modulkonfiguration inkl. Abhängigkeiten.
- `build.gradle.kts` & `settings.gradle.kts`: Projekt-Setup.

## Build-Hinweise
1. Android Studio Flamingo (oder neuer) öffnen und das Projekt importieren.
2. Ein Gerät oder Emulator mit Android 7.0 (API 24) oder neuer wählen.
3. Über **Build > Build Bundle(s) / APK(s) > Build APK(s)** ein APK erstellen.
4. Die Ausgabe findest du unter `app/build/outputs/apk/`.

## App-Funktionen
- Zeigt Hersteller-, Modell- und Build-Informationen an.
- Listet unterstützte ABIs und Hardware-Eigenschaften auf.
- Zeigt RAM-/Heap-Werte sowie internen und (falls vorhanden) externen Speicher.
- Zeigt Display-Auflösung und DPI.
- Listet alle verfügbaren Sensoren.
- Zeigt den aktuellen Batteriestand an.
