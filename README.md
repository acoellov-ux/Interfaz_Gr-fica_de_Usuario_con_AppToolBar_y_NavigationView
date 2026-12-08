# 📱 Portal Informativo UTEQ — Aplicación Móvil Android

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Supabase](https://img.shields.io/badge/Backend-Supabase-3ECF8E?style=for-the-badge&logo=supabase&logoColor=white)

Aplicación móvil nativa desarrollada en **Android Studio** con **Kotlin**, creada para consultar y visualizar en tiempo real las publicaciones institucionales de la **Universidad Técnica Estatal de Quevedo (UTEQ)** mediante el consumo de servicios web de **Supabase**.

---

## ✨ Módulos y Funcionalidades

La aplicación implementa componentes `ListView` con adaptadores personalizados (`BaseAdapter`), carga asíncrona de imágenes mediante **Glide** y apertura de enlaces externos con `Intent`:

| Módulo | Tabla en Supabase | Contenido Visualizado | Acción al Seleccionar |
| :--- | :--- | :--- | :--- |
| 📰 **Noticias Institucionales** | `noticias` | Últimas 10 noticias ordenadas por fecha, categoría, titular e imagen de portada. | Abre la noticia completa en el navegador web. |
| 🎬 **Resúmenes Semanales** | `videos_youtube` | Últimos 10 videos semanales con miniatura, título y fecha de emisión. | Reproduce el video directamente en YouTube o navegador. |
| 📖 **Revistas Mensuales** | `revistas` | Últimas 10 ediciones con portada lateral, año y mes de publicación. | Abre la edición completa en formato PDF. |

---

## 🛠️ Stack Tecnológico

* **Lenguaje de Programación:** Kotlin
* **Entorno de Desarrollo:** Android Studio
* **Base de Datos y API:** Supabase (PostgreSQL + políticas RLS de lectura pública)
* **SDK y Cliente HTTP:** Supabase Kotlin SDK (`postgrest-kt`) + `Ktor`
* **Gestión de Imágenes:** Glide
* **Navegación Externa:** Android `Intent` (`Intent.ACTION_VIEW`)

---

## 🚀 Instalación y Ejecución en el Laboratorio

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/acoellov-ux/App_UTEQ_SupaBase.git](https://github.com/acoellov-ux/App_UTEQ_SupaBase.git)