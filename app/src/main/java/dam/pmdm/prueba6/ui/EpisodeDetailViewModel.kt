package dam.pmdm.prueba6.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class EpisodeDetailViewModel : ViewModel() {

    private val _characters = MutableLiveData<List<Character>>()
    val characters: LiveData<List<Character>> = _characters

    fun loadEpisodeDetail(episodeId: String) {
        if (_characters.value != null) return

    }
}