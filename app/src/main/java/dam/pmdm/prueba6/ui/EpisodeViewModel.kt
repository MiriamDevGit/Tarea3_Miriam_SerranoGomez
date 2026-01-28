package dam.pmdm.prueba6.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dam.pmdm.prueba6.data.api.RetrofitInstance
import dam.pmdm.prueba6.data.model.episode
import kotlinx.coroutines.launch

class EpisodeViewModel : ViewModel() {
    private val _episodes = MutableLiveData<List<episode>>()
    val episodes: LiveData<List<episode>> = _episodes

    fun loadEpisodes() {
        viewModelScope.launch {
            try {
                _episodes.value = RetrofitInstance.api.getEpisodes().results
            } catch (e: Exception) {
                _episodes.value = emptyList()
            }
        }
    }

}