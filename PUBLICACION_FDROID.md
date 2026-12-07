# Publicación de AcortaLink en F-Droid

Estado a 7 de diciembre de 2026: repositorio público creado; solicitud de inclusión
NO enviada todavía. La aceptación corresponde a los mantenedores de F-Droid.

## Paquete preparado

- Identificador: org.rafaelpaz.acortalink.
- Versión propuesta: 1.0.1; versionCode: 2.
- Licencia MIT para código e icono.
- Solo permiso INTERNET y API nativa Android; sin bibliotecas externas de aplicación.
- Descripciones, icono y changelog Fastlane en español e inglés.
- Receta de compilación F-Droid y flujo GitHub Actions.
- Política de privacidad con dependencia de is.gd declarada.

## Pasos para publicar

1. Crear un repositorio público AcortaLink en la cuenta rafaelpazv-creator.
   Repositorio creado y verificado el 7 de diciembre de 2026.
2. Publicar el contenido de esta carpeta; excluir local.properties, .gradle,
   directorios build y cualquier clave de firma. Conservar gradle/wrapper.
3. Ejecutar la compilación de GitHub Actions con OpenJDK 17 y revisar su resultado.
4. Probar en Android: URL válida, URL inválida, alias ocupado, falta de conexión,
   copiar y compartir. Capturar pantallas reales; añadirlas en
   fastlane/metadata/android/en-US/images/phoneScreenshots/.
5. Etiquetar el commit validado como v1.0.1 y comprobar que coincide con la receta.
6. En un entorno F-Droid, copiar fdroid/org.rafaelpaz.acortalink.yml a la carpeta
   metadata/ de fdroiddata. Ejecutar fdroid readmeta, fdroid rewritemeta
   org.rafaelpaz.acortalink, fdroid lint org.rafaelpaz.acortalink y fdroid build
   org.rafaelpaz.acortalink. Estas verificaciones no se sustituyen por Android lint.
7. Solicitar inclusión en https://gitlab.com/fdroid/rfp/-/issues o abrir una merge
   request en fdroiddata con la receta verificada.

## Condiciones que hay que declarar

La política consultada pide normalmente 3 meses de desarrollo público, con
excepciones, entre ellas aplicaciones que ya tienen usuarios. El proyecto fue
creado en un chat el 14 de noviembre de 2026; eso no prueba desarrollo público ni
una base de usuarios. No inventar antigüedad pública, usuarios ni pruebas.

is.gd es un servicio externo fijo. La receta propone NonFreeNet y TetheredNet para
revisión del mantenedor. No afirmar que el backend del servicio tiene licencia MIT:
MIT se aplica al código de AcortaLink.

F-Droid puede firmar el APK con otra clave. Android no permite actualizar una
instalación firmada con una clave distinta; no perder la clave original y explicar
la transición a los usuarios antes de distribuir nuevas versiones.

No se incluyen claves de firma ni capturas simuladas. La existencia del repositorio,
el tag, la compilación de CI y el envío de la solicitud se deben verificar después
de realizarlos.

## Texto base para la solicitud (inglés)

App name: AcortaLink
Application ID: org.rafaelpaz.acortalink
License: MIT
Source (publish and verify before submitting):
https://github.com/rafaelpazv-creator/AcortaLink

Native Android URL shortener using is.gd with a custom alias, clipboard copying
and Android sharing. No bundled ads, analytics or proprietary SDKs. Requires
Internet; sends the destination URL and alias to is.gd to create a public link.
The service dependency is disclosed for NonFreeNet/TetheredNet review.

Build: OpenJDK 17, Gradle 8.9, AGP 8.7.3, Android platform 35, Build Tools 34.0.0.
Command: ./gradlew :app:assembleRelease :app:lintRelease
Proposed tag: v1.0.1, versionCode 2. Verify tag exists before submission.

Public development history: to be established. Existing user evidence: not yet
provided. Please evaluate the public development requirement and any applicable
exception; no exemption is assumed.

## Documentación oficial consultada

- https://f-droid.org/docs/Inclusion_Policy/
- https://f-droid.org/docs/Submitting_to_F-Droid_Quick_Start_Guide/
- https://f-droid.org/docs/Anti-Features/
