# Elementos de navegación e interacción

Proyecto Android sencillo para practicar elementos de navegación e interacción con el usuario. La pantalla principal permite ingresar una URL, confirmar con un checkbox y disparar una acción desde un botón.

## Objetivo

- Practicar el uso de `EditText`, `CheckBox` y `Button` en Android.
- Explorar la validación básica de entrada antes de ejecutar una acción.

## Stack

- Android SDK (compileSdk 36, targetSdk 36, minSdk 29)
- Java 11
- Gradle (Kotlin DSL)
- AndroidX + Material

## Estructura del proyecto

- `app/` modulo principal
- `app/src/main/res/layout/activity_main.xml` layout principal
- `app/src/main/java/` codigo de la UI y logica de la app

## Configuracion

Requiere Android Studio y JDK 11.

## Ejecucion

Desde Android Studio:

1. Abrir el proyecto.
2. Sincronizar Gradle.
3. Ejecutar en emulador o dispositivo.

Desde terminal:

```powershell
./gradlew.bat assembleDebug
```

## Pruebas

```powershell
./gradlew.bat test
./gradlew.bat connectedAndroidTest
```

## Paquete

- `com.lagserv.M4_AE501`

## Licencia

Uso educativo.

