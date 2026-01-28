package dam.pmdm.prueba6.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import dam.pmdm.prueba6.R

class EpisodeDetailActivity : AppCompatActivity() {

    private val viewModel: EpisodeDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val episodeId = intent.getStringExtra("episode_id") ?: return

        viewModel.loadEpisodeDetail(episodeId)

        viewModel.characters.observe(this) { characters ->

        }
    }
}