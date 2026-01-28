package dam.pmdm.prueba6.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dam.pmdm.prueba6.data.api.RetrofitInstance
import dam.pmdm.prueba6.data.model.character
import kotlinx.coroutines.launch

class CharacterViewModel: ViewModel() {
    private val _characters= MutableLiveData<List<character>>()
    val characters: LiveData<List<character>> = _characters

    /*fun loadCharacters() {
        viewModelScope.launch {
            try {
                _characters.value = RetrofitInstance.api.getCharacters().results
            } catch (e:Exception) {
                _characters.value = emptyList()
            }
        }
    }*/

}