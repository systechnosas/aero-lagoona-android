# Aero Lagoona — tema Frutiger Aero para Android

Tema independiente y no oficial, con paisaje original de ciudad ecofuturista, agua y burbujas, creado para utilizarse con **Spicetify Android patches**. No distribuye Spotify, parches, claves ni música.

Dos paletas oscuras: **Aqua** y **Lima**. Ambas mantienen texto blanco y secundaria clara. La imagen de fondo está incluida en el repositorio; no depende de servidores de terceros adicionales.

## Publicación e instalación

1. Crear un repositorio público de GitHub llamado `aero-lagoona-android`.
2. Subir el contenido de esta carpeta a la raíz (manifest.json, color.ini, user.css, README.md y assets/aero-lagoon.png).
3. Agregar el topic **spicetify-themes** desde la sección About del repositorio.
4. En Spotify con el parche Theme colors de Spicetify Android instalado, abrir Configuración > Spicetify > Appearance > Spicetify Marketplace.
5. Pulsar Refresh, buscar **Aero Lagoona**, elegir Aqua o Lima y reiniciar Spotify cuando sea necesario.
6. Ajustar Blur background image si se desea un fondo suave.

GitHub puede tardar en indexar un repositorio nuevo y el Marketplace tiene una caché propia. La disponibilidad en la búsqueda depende de este índice.

## Compatibilidad

El formato está diseñado según el código de Spicetify Android patches 1.4.0, objetivo Spotify 9.2.4.2644 ARM64. El archivo manifest.json enlaza los esquemas y el CSS. El importador de Android puede recuperar la imagen raster desde background-image y aplicar los colores. No se requiere instalar otro parche ni ejecutar JavaScript para el tema.

La compatibilidad de la instalación en un teléfono requiere prueba real. Algunas pantallas y colores de Spotify son fijos; animaciones, glassmorphism de escritorio y otros efectos CSS no se portan a Android. Este tema no se ha probado en un dispositivo todavía.

Si se necesita regresar a otro tema, se puede seleccionar un preset desde Appearance y reiniciar. Pegar el color.ini manualmente solo importa colores y puede quitar la imagen de fondo.

Proyecto personalizado; no está afiliado a Spotify. No se ha asignado licencia de redistribución independiente.

## Variante opcional: Aero Lagoona Neon (v1.1)

Busca **Aero Lagoona Neon** en el Marketplace y selecciona Aqua o Lima. Utiliza un fondo original con un marco verde-turquesa luminoso y esquinas redondeadas. El brillo forma parte de la imagen, no está animado, y no rodea las tarjetas por separado. Para apreciar mejor el contorno, desactiva Blur background image. El recorte del fondo puede variar según el tamaño de la pantalla.

El tema Aero Lagoona inicial conserva sus dos esquemas y su imagen sin modificaciones.
