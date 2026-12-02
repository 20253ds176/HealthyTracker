package com.example.healthytracker

import android.Manifest
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.bumptech.glide.Glide
import com.example.healthytracker.data.AppDatabase
import com.example.healthytracker.data.Habito
import com.example.healthytracker.data.DatosDiarios
import com.example.healthytracker.data.Usuario
import com.example.healthytracker.data.RegistroDiario
import com.example.healthytracker.recordatorios.RecordatorioWorker
import com.example.healthytracker.security.Cifrado
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var database: AppDatabase
    private lateinit var sensorManager: SensorManager
    private var sensorPasos: Sensor? = null
    private var registro = DatosDiarios(fecha = fechaActual())

    private lateinit var tvAgua: TextView
    private lateinit var tvEjercicio: TextView
    private lateinit var tvDescanso: TextView
    private lateinit var tvComidas: TextView
    private lateinit var tvPasos: TextView
    private lateinit var tvEstadoSensor: TextView

    private val permisoActividad = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedido ->
        if (concedido) iniciarSensor()
        else tvEstadoSensor.text = "Permiso de actividad no concedido"
    }

    private val permisoNotificaciones = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = AppDatabase.getDatabase(this)
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        sensorPasos = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR)

        tvAgua = findViewById(R.id.tvAgua)
        tvEjercicio = findViewById(R.id.tvEjercicio)
        tvDescanso = findViewById(R.id.tvDescanso)
        tvComidas = findViewById(R.id.tvComidas)
        tvPasos = findViewById(R.id.tvPasos)
        tvEstadoSensor = findViewById(R.id.tvEstadoSensor)

        // Glide carga una imagen local; la app no necesita internet.
        Glide.with(this).load(R.drawable.ic_launcher_foreground)
            .into(findViewById<ImageView>(R.id.imgLogo))

        findViewById<Button>(R.id.btnAgua).setOnClickListener {
            actualizarRegistro(registro.copy(aguaMl = registro.aguaMl + 250))
        }
        findViewById<Button>(R.id.btnEjercicio).setOnClickListener {
            actualizarRegistro(registro.copy(ejercicioMin = registro.ejercicioMin + 10))
        }
        findViewById<Button>(R.id.btnDescanso).setOnClickListener {
            actualizarRegistro(registro.copy(descansoHoras = registro.descansoHoras + 1))
        }
        findViewById<Button>(R.id.btnComida).setOnClickListener {
            actualizarRegistro(registro.copy(comidas = registro.comidas + 1))
        }
        findViewById<Button>(R.id.btnPasosManual).setOnClickListener {
            actualizarRegistro(registro.copy(pasos = registro.pasos + 100))
            Toast.makeText(this, "Se agregaron 100 pasos de prueba", Toast.LENGTH_SHORT).show()
        }

        cargarRegistro()
        prepararRecordatorios()
        solicitarPermisos()
    }

    private fun fechaActual(): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    }

    private fun cargarRegistro() {
        lifecycleScope.launch {
            val datos = withContext(Dispatchers.IO) {
                val dao = database.healthyDao()

                // Se crea un usuario y el catálogo de hábitos la primera vez.
                if (dao.obtenerUsuario() == null) {
                    dao.guardarUsuario(Usuario(nombre = "Usuario"))
                }
                if (dao.obtenerHabitos().isEmpty()) {
                    dao.guardarHabitos(
                        listOf(
                            Habito(nombre = "Agua", unidad = "ml", objetivo = 2000),
                            Habito(nombre = "Ejercicio", unidad = "minutos", objetivo = 30),
                            Habito(nombre = "Descanso", unidad = "horas", objetivo = 8),
                            Habito(nombre = "Alimentación", unidad = "comidas", objetivo = 3),
                            Habito(nombre = "Pasos", unidad = "pasos", objetivo = 6000)
                        )
                    )
                }
                val guardado = dao.obtenerRegistro(fechaActual())
                if (guardado == null) {
                    DatosDiarios(fecha = fechaActual())
                } else {
                    val json = JSONObject(Cifrado.descifrar(guardado.datosCifrados))
                    DatosDiarios(
                        fecha = guardado.fecha,
                        aguaMl = json.optInt("aguaMl"),
                        ejercicioMin = json.optInt("ejercicioMin"),
                        descansoHoras = json.optInt("descansoHoras"),
                        comidas = json.optInt("comidas"),
                        pasos = json.optInt("pasos")
                    )
                }
            }
            registro = datos
            mostrarDatos()
            guardarRegistro()
        }
    }

    private fun actualizarRegistro(nuevo: DatosDiarios) {
        registro = nuevo
        mostrarDatos()
        guardarRegistro()
        ToneGenerator(AudioManager.STREAM_NOTIFICATION, 70)
            .startTone(ToneGenerator.TONE_PROP_ACK, 120)
    }

    private fun mostrarDatos() {
        tvAgua.text = "${registro.aguaMl} ml"
        tvEjercicio.text = "${registro.ejercicioMin} min"
        tvDescanso.text = "${registro.descansoHoras} h"
        tvComidas.text = "${registro.comidas}"
        tvPasos.text = "${registro.pasos}"
    }

    private fun guardarRegistro() {
        lifecycleScope.launch(Dispatchers.IO) {
            val json = JSONObject()
                .put("aguaMl", registro.aguaMl)
                .put("ejercicioMin", registro.ejercicioMin)
                .put("descansoHoras", registro.descansoHoras)
                .put("comidas", registro.comidas)
                .put("pasos", registro.pasos)
                .toString()

            val registroSeguro = RegistroDiario(
                fecha = registro.fecha,
                datosCifrados = Cifrado.cifrar(json)
            )
            database.healthyDao().guardarRegistro(registroSeguro)
        }
    }

    private fun solicitarPermisos() {
        if (Build.VERSION.SDK_INT >= 29 &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            permisoActividad.launch(Manifest.permission.ACTIVITY_RECOGNITION)
        } else {
            iniciarSensor()
        }

        if (Build.VERSION.SDK_INT >= 33 &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            permisoNotificaciones.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    private fun iniciarSensor() {
        if (sensorPasos == null) {
            tvEstadoSensor.text = "Este dispositivo no cuenta con sensor de pasos"
            return
        }
        val registrado = sensorManager.registerListener(
            this, sensorPasos, SensorManager.SENSOR_DELAY_NORMAL
        )
        tvEstadoSensor.text = if (registrado) {
            "Sensor de pasos activo"
        } else {
            "No fue posible activar el sensor"
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_DETECTOR) {
            actualizarRegistro(registro.copy(pasos = registro.pasos + 1))
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) { }

    override fun onResume() {
        super.onResume()
        if (::sensorManager.isInitialized) {
            if (Build.VERSION.SDK_INT < 29 ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACTIVITY_RECOGNITION)
                == PackageManager.PERMISSION_GRANTED
            ) iniciarSensor()
        }
    }

    override fun onPause() {
        super.onPause()
        if (::sensorManager.isInitialized) sensorManager.unregisterListener(this)
    }

    private fun prepararRecordatorios() {
        val solicitud = PeriodicWorkRequestBuilder<RecordatorioWorker>(
            15, TimeUnit.MINUTES
        ).build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "recordatorio_habitos",
            ExistingPeriodicWorkPolicy.KEEP,
            solicitud
        )
    }
}
