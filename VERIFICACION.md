# Verificación — 7 diciembre 2026

- Gradle 8.9 y distribución verificada mediante SHA-256 oficial.
- AGP 8.7.3, Android SDK 35 y Build Tools 34.0.0.
- Entorno local: OpenJDK 21; CI configurada con OpenJDK 17.
- `:app:assembleRelease :app:lintRelease`: BUILD SUCCESSFUL.
- Android lint: 0 errores y 5 advertencias.
- Advertencias: targetSdk 34 antiguo, AGP con versiones posteriores disponibles,
  reglas modernas de extracción de datos no definidas y dos textos no extraídos
  a recursos para traducción. No se han silenciado estas advertencias.
- Corregidos los dos IDs numéricos del formulario por recursos Android estables.
- APK generado sin firma; SHA-256: f02ba87f87c008bd32054258a92dc7f776bc67f1eb68af24acd3fea3b7cceacc.
- YAML de receta parseado y versionCode 2 verificado.
- Gradle wrapper generado satisfactoriamente con checksum de distribución fijado.
- Sin prueba en dispositivo/emulador ni capturas reales en esta sesión.
- No ejecutados fdroid lint ni fdroid build. La receta aún requiere esas pruebas.
- Repositorio, etiqueta de versión y solicitud de inclusión aún sin publicar.
