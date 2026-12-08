
package ec.edu.uteq.noticias

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView
    private lateinit var toolbar: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar componentes
        drawerLayout = findViewById(R.id.drawer_layout)
        navigationView = findViewById(R.id.nav_view)
        toolbar = findViewById(R.id.toolbar)

        // Configurar Toolbar
        setSupportActionBar(toolbar)

        toolbar.setNavigationOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        // Mostrar pantalla inicial
        if (savedInstanceState == null) {
            mostrarFragment(InicioFragment(), "Inicio")
            navigationView.setCheckedItem(R.id.nav_inicio)
        }

        // Configurar navegación del menú lateral
        navigationView.setNavigationItemSelectedListener { item ->

            when (item.itemId) {

                R.id.nav_inicio -> {
                    mostrarFragment(InicioFragment(), "Inicio")
                }

                R.id.nav_perfil -> {
                    mostrarFragment(PerfilFragment(), "Perfil")
                }

                R.id.nav_configuracion -> {
                    mostrarFragment(
                        ConfiguracionFragment(),
                        "Configuración"
                    )
                }

                R.id.nav_acerca -> {
                    mostrarFragment(AcercaDeFragment(), "Acerca de")
                }

                else -> return@setNavigationItemSelectedListener false
            }

            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        // Gestionar botón Atrás
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {

                override fun handleOnBackPressed() {

                    if (drawerLayout.isDrawerOpen(GravityCompat.START)) {

                        // Cerrar menú lateral
                        drawerLayout.closeDrawer(GravityCompat.START)

                    } else if (
                        navigationView.checkedItem?.itemId != R.id.nav_inicio
                    ) {

                        // Regresar a Inicio
                        navigationView.setCheckedItem(R.id.nav_inicio)
                        mostrarFragment(InicioFragment(), "Inicio")

                    } else {

                        // Salir de la aplicación
                        finish()
                    }
                }
            }
        )
    }

    // Método para cambiar de fragmento
    private fun mostrarFragment(
        fragment: Fragment,
        titulo: String
    ) {

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()

        supportActionBar?.title = titulo
    }
}
