package dam.pmdm.prueba6.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.firebase.ui.auth.AuthUI
import com.firebase.ui.auth.FirebaseAuthUIActivityResultContract
import com.firebase.ui.auth.data.model.FirebaseAuthUIAuthenticationResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import dam.pmdm.prueba6.R
import dam.pmdm.prueba6.data.model.episode
import dam.pmdm.prueba6.databinding.ActivityMainBinding
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.widget.Toolbar
import androidx.appcompat.app.AlertDialog
import androidx.core.view.GravityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: EpisodeAdapter
    private lateinit var drawerToggle: ActionBarDrawerToggle


    private val episodeViewModel: EpisodeViewModel by viewModels()
    private var user: FirebaseUser? = null
    private val signInLauncher = registerForActivityResult(
        FirebaseAuthUIActivityResultContract(),
    ) { res ->
        this.onSignInResult(res)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        user = FirebaseAuth.getInstance().currentUser
        if (user != null)
            showMain()
        else
            showLogin()

    }

    private fun showLogin() {

        val providers = arrayListOf(
            AuthUI.IdpConfig.EmailBuilder().build(),
            AuthUI.IdpConfig.PhoneBuilder().build(),
        )

        val signInIntent = AuthUI.getInstance()
            .createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .build()
        signInLauncher.launch(signInIntent)
    }

    private fun showMain() {

        setContentView(binding.root)

        // TOOLBAR
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // DRAWER
        val drawerLayout: DrawerLayout = findViewById(R.id.drawerLayout)

        drawerToggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.app_name,
            R.string.app_name
        )

        drawerLayout.addDrawerListener(drawerToggle)
        drawerToggle.syncState()

        // BOTÓN CERRAR SESIÓN
        //binding.cerrarButton.setOnClickListener { cerrarSesion() }

        // RECYCLER
        adapter = EpisodeAdapter(emptyList()) { episode ->
            openEpisodeDetail(episode)
        }

        binding.recyclerEpisodios.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerEpisodios.adapter = adapter

        // MENÚ LATERAL
        val navigationView = findViewById<com.google.android.material.navigation.NavigationView>(
            R.id.navigationView
        )

        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.menu_episodios -> {
                    recargarEpisodios()
                    binding.drawerLayout.closeDrawer(GravityCompat.START)
                    true
                }
                R.id.menu_estadistica -> {

                    true
                }

                R.id.menu_acerca -> {
                    mostrarDialogoAcercaDe()
                    true
                }

                R.id.menu_logout -> {
                    cerrarSesion()
                    true
                }

                else -> false
            }
        }

        episodeViewModel.episodes.observe(this) { list ->
            adapter.updateData(list)
        }
        episodeViewModel.loadEpisodes()
    }
    private fun recargarEpisodios() {
        // Vaciar lista
        adapter.updateData(emptyList())

        // Volver a pedir los datos
        episodeViewModel.loadEpisodes()
    }
    private fun mostrarDialogoAcercaDe() {
        val versionName = packageManager
            .getPackageInfo(packageName, 0)
            .versionName

        AlertDialog.Builder(this)
            .setTitle("Acerca de")
            .setMessage("Desarrollador: MIRIAM SERRANO GÓMEZ\n"
                    + "Versión $versionName")
            .setPositiveButton("Cerrar", null)
            .show()
    }

    private fun openEpisodeDetail(episode: episode) {
        val intent = Intent(this, EpisodeDetailActivity::class.java)
        intent.putExtra("episode_id", episode.episode)
        startActivity(intent)
    }

    private fun onSignInResult(result: FirebaseAuthUIAuthenticationResult) {
        val response = result.idpResponse
        if (result.resultCode == RESULT_OK) {

            user = FirebaseAuth.getInstance().currentUser

            showMain()
            recargarEpisodios()
        } else {
            Toast.makeText(
                this,
                "error sign in",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun cerrarSesion() {
        AuthUI.getInstance()
            .signOut(this)
            .addOnCompleteListener {
                recreate()
            }
            //showMain()

    }

}