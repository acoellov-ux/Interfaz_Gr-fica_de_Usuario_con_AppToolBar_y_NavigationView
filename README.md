# 📱 Implementación de NavigationView en una Aplicación Móvil Android

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![UI](https://img.shields.io/badge/UI-Material%20Design%20%7C%20Fragments-1976D2?style=for-the-badge)

Aplicación móvil nativa desarrollada en **Android Studio** con **Kotlin**, orientada a implementar un menú de navegación lateral mediante `DrawerLayout`, `NavigationView` y `Toolbar` para desplazarse entre distintas secciones usando `Fragment` sin necesidad de reiniciar la `Activity`[cite: 2].

## ✨ Módulos y Funcionalidades

La interfaz organiza la navegación lateral y el cambio dinámico de vistas mediante componentes nativos de Android y transacciones de fragmentos[cite: 2]:

| Componente / Sección | Recurso / Implementación | Comportamiento / Función |
| :--- | :--- | :--- |
| 🗂️ **Contenedor Principal** | `DrawerLayout` | Integra el menú lateral desplegable junto con el contenedor del contenido principal[cite: 2]. |
| 📌 **Menú Lateral** | `NavigationView` + `res/menu/` | Presenta al menos cuatro opciones de navegación y un encabezado personalizado (`XML`) con identidad visual[cite: 2]. |
| 🧭 **Barra Superior** | `Toolbar` | Muestra el título de la sección activa y permite abrir el panel lateral[cite: 2]. |
| 🧩 **Secciones (Fragments)** | `FragmentManager` y `FragmentTransaction` | Reemplaza dinámicamente el contenido central según la opción seleccionada (mínimo cuatro `Fragment` diferenciados)[cite: 2]. |
| 🔄 **Estado de Navegación** | `setNavigationItemSelectedListener` | Identifica la opción elegida, actualiza el título de la `Toolbar`, marca el ítem activo y cierra el menú automáticamente[cite: 2]. |

## 🛠️ Stack Tecnológico

* **Lenguaje de Programación:** Kotlin[cite: 2]
* **Entorno de Desarrollo:** Android Studio[cite: 2]
* **Interfaz y Navegación:** `DrawerLayout`, `NavigationView`, `Toolbar`, `Fragment` (`FragmentManager` / `FragmentTransaction`) y recursos XML (`res/layout/`, `res/menu/`)[cite: 2]
* **Diseño Visual:** Componentes de Material Design y encabezado personalizado en XML[cite: 2]

## 🚀 Ejecución y Pruebas

1. Abrir el proyecto en **Android Studio**[cite: 2].
2. Esperar la sincronización de Gradle y ejecutar la aplicación en un **emulador** o **dispositivo físico Android**[cite: 2].
3. Comprobar la apertura y cierre automático del menú lateral, el resaltado de la opción activa, la actualización del título en la `Toolbar` y la carga de cada uno de los `Fragment`[cite: 2].
