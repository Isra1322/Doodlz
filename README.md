# Doodlz

Aplicación sencilla de dibujo para Android. Permite dibujar libremente sobre un lienzo en blanco, personalizar el color y grosor del pincel, borrar agitando el dispositivo, guardar tus creaciones en la galería e imprimirlas.

---

## ¿Cómo funciona la app?

Al abrir **Doodlz**, entras directamente a un lienzo blanco listo para dibujar con el dedo (soporta varios dedos a la vez). En la barra superior tienes las siguientes herramientas:

- **Color:** permite elegir cualquier color ajustando transparencia (Alfa), Rojo, Verde y Azul.
- **Grosor de línea:** cambia el tamaño del pincel con una vista previa antes de aplicarlo.
- **Borrar dibujo:** limpia todo el lienzo tras confirmar. También puedes **agitar el teléfono** para abrir la opción de borrar rápidamente.
- **Guardar:** guarda el dibujo como imagen `.jpg` en la galería del dispositivo (en la carpeta `Pictures/Doodlz` en Android 10 o superior).
- **Imprimir:** envía el dibujo al servicio de impresión de Android (o permite guardarlo como PDF desde el diálogo de impresión).

> **Nota:** En pantallas verticales, las opciones *Guardar* e *Imprimir* aparecen dentro del menú de tres puntos (`⋮`) en la esquina superior derecha. Al girar el teléfono, el dibujo se conserva y todas las herramientas se muestran en la barra superior. Está disponible en **español** e **inglés** según el idioma del dispositivo.

---

## Requisitos

- **Android Studio** instalado en tu computadora.
- **Teléfono Android** con **Android 7.0 (API 24) o superior**, o **BlueStacks** instalado.

---

## Cómo ejecutar la app rápidamente

Primero, abre este proyecto en **Android Studio** (`File > Open` y selecciona la carpeta `Doodlz`) y espera un momento a que termine de cargar/sincronizar el proyecto.

### Opción 1: Con un teléfono Android por cable USB

1. **Activa las opciones de desarrollador en tu teléfono:**
   - Ve a **Ajustes > Acerca del teléfono** (o *Información del teléfono*).
   - Toca **7 veces seguidas** sobre **Número de compilación** hasta que aparezca el mensaje *"¡Ahora eres desarrollador!"*.
2. **Activa la depuración USB:**
   - Entra a **Ajustes > Sistema > Opciones de desarrollador** (la ruta puede variar según la marca).
   - Activa **Depuración por USB**.
3. **Conecta el teléfono a la PC** con el cable USB (asegúrate de que el cable permita transferencia de datos).
   - En la pantalla del teléfono aparecerá una ventana pidiendo *"¿Permitir depuración por USB?"* → Marca *"Permitir siempre"* y acepta.
4. **Ejecuta la app:**
   - En Android Studio, verifica que el nombre de tu teléfono aparezca arriba en la barra de dispositivos.
   - Haz clic en el botón verde **Run (▶)** y la app se instalará y abrirá automáticamente en tu teléfono.

---

### Opción 2: Con BlueStacks

1. **Activa ADB en BlueStacks:**
   - Abre **BlueStacks**.
   - Ve a **Ajustes** (ícono de engranaje) > **Avanzado**.
   - Activa la opción **Puente de depuración Android (ADB)**.
   - Toma nota del puerto que muestra (por defecto suele ser `127.0.0.1:5555`).
2. **Verifica que Android Studio lo detecte:**
   - Con BlueStacks abierto, debería aparecer en la lista de dispositivos de Android Studio (arriba junto al botón ▶).
   - **Si no aparece automáticamente**, abre la terminal de Android Studio (pestaña *Terminal* abajo) y ejecuta:
     ```bash
     adb connect 127.0.0.1:5555
     ```
     *(Si BlueStacks te muestra otro puerto en Ajustes > Avanzado, reemplaza `5555` por ese número).*
3. **Ejecuta la app:**
   - Selecciona el dispositivo de BlueStacks en Android Studio y presiona **Run (▶)**.
   - La app se instalará y se abrirá dentro de BlueStacks.

---

### Tip adicional: generar el APK directamente

Si prefieres generar el archivo `.apk` para instalarlo manualmente en tu teléfono o arrastrarlo a BlueStacks:

1. En Android Studio ve a **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Cuando termine, haz clic en **locate** en la notificación para abrir la carpeta donde se generó `app-debug.apk`.
