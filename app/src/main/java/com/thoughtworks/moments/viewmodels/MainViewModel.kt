package com.thoughtworks.moments.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thoughtworks.moments.api.MomentRepository
import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(
    private val repository: MomentRepository
) : ViewModel() {

    private var cachedTweets: List<Tweet> = emptyList()
    private var currVisibleTweets = mutableListOf<Tweet>()

    private val _userState = MutableStateFlow<MainScreenState<User>>(MainScreenState.Loading)
    val userState = _userState.asStateFlow()

    private val _tweetState =
        MutableStateFlow<MainScreenState<List<Tweet>>>(MainScreenState.Loading)
    val tweetsState = _tweetState.asStateFlow()


    companion object {
        private const val PAGE_TWEET_COUNT = 5
    }

    fun initialize(){
        loadUser()
        loadTweets()
    }

   private fun loadUser() {
        viewModelScope.launch {
            _userState.value = MainScreenState.Loading
            try {
                val user = repository.fetchUser()
                _userState.value = MainScreenState.Success(user)
            } catch (e: Exception) {
                e.printStackTrace()
                _userState.value = MainScreenState.Error(e.message ?: "Ha ocurrido un error")
            }
        }
    }

    val tweets: MutableStateFlow<List<Tweet>> = MutableStateFlow<List<Tweet>>(emptyList())

    private var allTweets: List<Tweet> = emptyList()

    private fun loadTweets() {
        viewModelScope.launch {
            _tweetState.value = MainScreenState.Loading
            try {
                allTweets = repository.fetchTweets()
                cachedTweets = allTweets.filter { !it.content.isNullOrEmpty() }
                currVisibleTweets.clear()
                loadMoreTweets()
            } catch (e: Exception) {
                e.printStackTrace()
                _tweetState.value = MainScreenState.Error(e.message ?: "Ha ocurrido un error")
            }

        }
    }

    fun loadMoreTweets() {
        if(currVisibleTweets.size >= cachedTweets.size){
            //Log.d("PAGER", "Fin alcanzado, no hay más items")
            return
        }

        //Log.d("PAGER", "Cargando batch, Valor Actual: ${currVisibleTweets.size}")

        val startPos = currVisibleTweets.size
        val endPos = (startPos + PAGE_TWEET_COUNT).coerceAtMost(cachedTweets.size)

        val newBatch = cachedTweets.subList(startPos, endPos)
        //Log.d("PAGER", "Nuevo Tamaño Detectado: ${currVisibleTweets.size}")

        currVisibleTweets.addAll(newBatch)
        _tweetState.value = MainScreenState.Success(currVisibleTweets.toList())
    }

}