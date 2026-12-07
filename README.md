# AcortaLink

Aplicación nativa Android del Dr. Rafael Paz para acortar direcciones con un alias
personalizado mediante is.gd. Android 6.0 o posterior. Licencia MIT.

## Uso

Introduce una dirección HTTP/HTTPS y un alias de 5 a 30 letras ASCII, números o
guiones bajos. Pulsa Crear enlace; después puedes copiarlo o compartirlo.
El alias debe estar disponible. Requiere Internet y depende de is.gd.

## Compilación

Requisitos: OpenJDK 17, Android SDK Platform 35, Build Tools 34.0.0 y Gradle 8.9.
Android Gradle Plugin 8.7.3. No hay dependencias externas de la aplicación.
Configura ANDROID_HOME o local.properties con sdk.dir y ejecuta:

```sh
gradle :app:assembleRelease :app:lintRelease
```

Si está incluido el wrapper, puedes usar `./gradlew` en lugar de `gradle`.
El APK de release queda en app/build/outputs/apk/release/ y no está firmado.
No contiene claves privadas. No se garantiza identidad binaria con el APK
original 1.0. F-Droid construye y firma sus propias versiones.

## Privacidad

La URL y el alias se envían a is.gd para generar un enlace público. No hay
publicidad ni analítica integrada. Ver PRIVACY.md. Dependencia de servicio externo
para revisión de la etiqueta NonFreeNet por F-Droid.

## Publicación

Versión preparada: 1.0.1 (código 2). La receta de F-Droid está en
`fdroid/org.rafaelpaz.acortalink.yml`; el repositorio público es
https://github.com/rafaelpazv-creator/AcortaLink.
Tras comprobar la compilación, etiquetar el commit de release como `v1.0.1`.
Consultar PUBLICACION_FDROID.md antes de solicitar inclusión.

Copyright (c) 2026 Rafael Martin Paz Villalobos. Código e iconos bajo MIT. Wrapper Gradle bajo Apache-2.0; ver THIRD_PARTY_NOTICES.md.
