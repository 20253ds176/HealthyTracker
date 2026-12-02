# Healthy Tracker

Proyecto académico Android desarrollado con Kotlin y XML.

## Requisitos
- Android Studio.
- JDK 17.
- Android SDK 35.
- Dispositivo/emulador Android 8.0 (API 26) o superior.

## Cómo abrir
1. Descomprime `HealthyTracker.zip`.
2. En Android Studio selecciona **Open**.
3. Selecciona la carpeta `HealthyTracker`.
4. Si Android Studio solicita configurar Gradle, permite que descargue la distribución requerida y espera a que termine la sincronización.
5. Ejecuta la aplicación en un emulador o teléfono.

## Funciones incluidas
- Registro diario de agua, ejercicio, descanso y comidas.
- Persistencia local con Room (SQLite).
- Sensor de pasos `TYPE_STEP_DETECTOR`, cuando el dispositivo lo incluye.
- Botón de prueba para agregar 100 pasos si el emulador no tiene sensor.
- Iconos y sonido breve de confirmación.
- Recordatorios periódicos mediante WorkManager.
- Glide para cargar un recurso gráfico local.
- Cifrado AES/GCM con clave guardada en Android Keystore.
- Solicitud de permisos para actividad física y notificaciones.

## Consideraciones
- La aplicación no requiere conexión a internet.
- WorkManager ejecuta recordatorios periódicos con un intervalo mínimo de 15 minutos; Android puede ajustar el momento exacto por ahorro de batería.
- El sensor de pasos depende del hardware del dispositivo. El botón de prueba permite revisar el contador en emuladores sin sensor.
- Los datos se guardan localmente. Todos los valores del registro diario (agua, ejercicio, descanso, comidas y pasos) se convierten a JSON y se cifran con AES/GCM antes de guardarse en Room. La clave se administra mediante Android Keystore.

## Estructura
- `data/`: entidades, DAO y base de datos Room.
- `security/`: cifrado AES/GCM.
- `recordatorios/`: tarea de WorkManager.
- `MainActivity.kt`: pantalla principal, controles y sensor.
- `res/layout/`: interfaz XML.


## Control de versiones con Git y GitHub
Después de abrir el proyecto, crea el repositorio local desde la terminal de Android Studio:

```bash
git init
git add .
git commit -m "Primer commit: estructura de Healthy Tracker"
git branch desarrollo
git switch desarrollo
```

Realiza un cambio pequeño (por ejemplo, ajustar un texto de la pantalla) y guarda el avance:

```bash
git add .
git commit -m "Agrega mejoras a la pantalla principal"
git switch main
git merge desarrollo
```

Crea un repositorio vacío en GitHub y copia la URL que GitHub te proporcione:

```bash
git remote add origin URL_DE_TU_REPOSITORIO
git push -u origin main
git push -u origin desarrollo
```

Sustituye `URL_DE_TU_REPOSITORIO` por la dirección real de tu repositorio. No se incluye un enlace remoto porque debe crearse desde tu cuenta de GitHub.
