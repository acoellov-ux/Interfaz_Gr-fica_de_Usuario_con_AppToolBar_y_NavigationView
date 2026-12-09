# Implementación de NavigationView en una Aplicación Móvil Android

Aplicación móvil nativa desarrollada en Android Studio utilizando Kotlin, diseñada para implementar un menú de navegación lateral mediante `DrawerLayout`, `NavigationView` y `Toolbar`, permitiendo cambiar entre distintas secciones mediante `Fragment` sin reiniciar la `Activity`.

## Características y Arquitectura

- **Contenedor principal (`DrawerLayout`):** Integra el menú lateral desplegable con el contenido principal de la aplicación.
- **Menú lateral (`NavigationView`):** Configurado con al menos cuatro opciones de navegación definidas en un recurso XML (`res/menu/`) y un encabezado personalizado (`XML`) con información visual e identificación de la app.
- **Barra superior (`Toolbar`):** Muestra el título correspondiente a la sección (`Fragment`) activa y permite abrir el menú lateral.
- **Navegación dinámica con `Fragment`:** Gestiona la selección de opciones mediante `setNavigationItemSelectedListener` y reemplaza el contenido principal usando `FragmentManager` y `FragmentTransaction`.
- **Comportamiento del menú:** Cierra automáticamente el `DrawerLayout` tras seleccionar una opción y mantiene resaltado el ítem activo.

## Estructura Principal del Proyecto

- `res/layout/`: Layout principal con `DrawerLayout`, `Toolbar`, `NavigationView` y contenedor de fragmentos, encabezado del menú y layouts de cada `Fragment`.
- `res/menu/`: Archivo XML con las opciones del menú lateral.
- `Fragment` (mínimo 4): Cada fragmento cuenta con su propio diseño y contenido independiente.
- `MainActivity`: Configura `Toolbar`, `DrawerLayout` y `NavigationView`, maneja los eventos del menú y ejecuta las transacciones de `Fragment`.

## Capturas de Pantalla

> Reemplaza o sube tus imágenes al repositorio (por ejemplo, en una carpeta `screenshots/`) y ajusta las rutas si usas otro nombre.

### Menú Lateral Desplegado
![Menú lateral desplegado](screenshots/menu_lateral.png)

### Secciones (Fragments)
| Sección 1 | Sección 2 |
| :---: | :---: |
| ![Sección 1](screenshots/fragment_1.png) | ![Sección 2](screenshots/fragment_2.png) |

| Sección 3 | Sección 4 |
| :---: | :---: |
| ![Sección 3](screenshots/fragment_3.png) | ![Sección 4](screenshots/fragment_4.png) |

## Ejecución y Pruebas

1. Abrir el proyecto en **Android Studio**.
2. Sincronizar Gradle y ejecutar la aplicación en un **emulador** o **dispositivo físico Android**.
3. Verificar que al pulsar cada opción del menú lateral se cargue el `Fragment` correspondiente, se actualice el título de la `Toolbar` y se cierre el cajón de navegación.
