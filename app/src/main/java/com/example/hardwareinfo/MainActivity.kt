package com.example.hardwareinfo

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.os.StatFs
import android.util.DisplayMetrics
import androidx.appcompat.app.AppCompatActivity
import com.example.hardwareinfo.databinding.ActivityMainBinding
import java.text.DecimalFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.hardwareInfoText.text = buildHardwareReport()
    }

    private fun buildHardwareReport(): String {
        val sb = StringBuilder()

        sb.appendLine("=== Gerät ===")
        sb.appendLine("Hersteller: ${Build.MANUFACTURER}")
        sb.appendLine("Modell: ${Build.MODEL}")
        sb.appendLine("Marke: ${Build.BRAND}")
        sb.appendLine("Gerät: ${Build.DEVICE}")
        sb.appendLine("Produkt: ${Build.PRODUCT}")
        sb.appendLine("Board: ${Build.BOARD}")
        sb.appendLine("Hardware: ${Build.HARDWARE}")
        sb.appendLine("Supported ABIs: ${Build.SUPPORTED_ABIS.joinToString()}")

        sb.appendLine()
        sb.appendLine("=== Android ===")
        sb.appendLine("Version: ${Build.VERSION.RELEASE}")
        sb.appendLine("SDK: ${Build.VERSION.SDK_INT}")
        sb.appendLine("Build: ${Build.DISPLAY}")
        sb.appendLine("Radio/Baseband: ${Build.getRadioVersion() ?: "Unbekannt"}")

        sb.appendLine()
        sb.appendLine("=== CPU & Speicher ===")
        sb.appendLine("Kerne: ${Runtime.getRuntime().availableProcessors()}")
        sb.appendLine("Max. Heap (MB): ${bytesToMb(Runtime.getRuntime().maxMemory())}")

        val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memoryInfo = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(memoryInfo)
        sb.appendLine("Verfügbarer RAM (MB): ${bytesToMb(memoryInfo.availMem)}")
        sb.appendLine("Gesamt RAM (MB): ${bytesToMb(memoryInfo.totalMem)}")

        sb.appendLine()
        sb.appendLine("=== Speicherplatz ===")
        val internalStats = StatFs(Environment.getDataDirectory().path)
        sb.appendLine("Interner Speicher frei (GB): ${bytesToGb(internalStats.availableBytes)}")
        sb.appendLine("Interner Speicher gesamt (GB): ${bytesToGb(internalStats.totalBytes)}")

        val externalStorage = getExternalFilesDir(null)
        if (externalStorage != null) {
            val externalStats = StatFs(externalStorage.path)
            sb.appendLine("Externer Speicher frei (GB): ${bytesToGb(externalStats.availableBytes)}")
            sb.appendLine("Externer Speicher gesamt (GB): ${bytesToGb(externalStats.totalBytes)}")
        } else {
            sb.appendLine("Externer Speicher: nicht verfügbar")
        }

        sb.appendLine()
        sb.appendLine("=== Anzeige ===")
        val metrics: DisplayMetrics = resources.displayMetrics
        val densityDpi = metrics.densityDpi
        val widthPx = metrics.widthPixels
        val heightPx = metrics.heightPixels
        sb.appendLine("Auflösung: ${widthPx}x${heightPx} px")
        sb.appendLine("Dichte: ${densityDpi} dpi")

        sb.appendLine()
        sb.appendLine("=== Sensoren ===")
        val sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val sensors: List<Sensor> = sensorManager.getSensorList(Sensor.TYPE_ALL)
        if (sensors.isEmpty()) {
            sb.appendLine("Keine Sensoren gefunden")
        } else {
            sensors.forEach { sensor ->
                sb.appendLine("• ${sensor.name} (${sensor.type})")
            }
        }

        sb.appendLine()
        sb.appendLine("=== Batterie ===")
        val batteryStatus = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val level = batteryStatus?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = batteryStatus?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val batteryPct = if (level >= 0 && scale > 0) level * 100 / scale else -1
        sb.appendLine("Ladung: ${if (batteryPct >= 0) "$batteryPct%" else "Unbekannt"}")

        return sb.toString()
    }

    private fun bytesToMb(bytes: Long): String {
        val formatter = DecimalFormat("#,##0")
        val mb = bytes / (1024.0 * 1024.0)
        return formatter.format(mb)
    }

    private fun bytesToGb(bytes: Long): String {
        val formatter = DecimalFormat("#,##0.0")
        val gb = bytes / (1024.0 * 1024.0 * 1024.0)
        return formatter.format(gb)
    }
}
