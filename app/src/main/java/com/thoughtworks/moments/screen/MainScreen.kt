package com.thoughtworks.moments.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.thoughtworks.moments.api.MomentRepository
import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.User
import com.thoughtworks.moments.screen.components.TweetItem
import com.thoughtworks.moments.screen.components.UserHeader
import com.thoughtworks.moments.viewmodels.MainScreenState
import com.thoughtworks.moments.viewmodels.MainViewModel

@Composable
fun MainScreen(
    mainViewModel: MainViewModel
) {

    val userState by mainViewModel.userState.collectAsStateWithLifecycle()
    val tweetsState by mainViewModel.tweetsState.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    var tweets by remember { mutableStateOf(emptyList<Tweet>()) }
    var user by remember { mutableStateOf<User?>(null) }
    val endOfListReached by remember {
        derivedStateOf {
            listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index == listState.layoutInfo.totalItemsCount - 1
        }
    }

    LaunchedEffect(endOfListReached) {
        if (endOfListReached) {
            mainViewModel.loadMoreTweets()
        }
    }
    Scaffold { paddingValues ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)

        ) {
            when(val twtState = tweetsState){
                is MainScreenState.Loading -> {}
                is MainScreenState.Success -> {
                    tweets = twtState.data
                }
                is MainScreenState.Error -> {}
            }
            items(tweets.size + 1) { index ->
                if (index == 0) {
                    when(val usrState = userState){
                        is MainScreenState.Loading -> {}
                        is MainScreenState.Success -> {
                            user = usrState.data
                            user?.let { it ->
                                UserHeader(it)
                            }
                        }
                        is MainScreenState.Error -> {}
                    }
                } else {
                    TweetItem(tweets[index - 1])
                }
            }
        }
    }
}


@Preview
@Composable
fun MainScreenPreview() {
    val tempRepo = object : MomentRepository() {
        override suspend fun fetchUser(): User {
            return fetchUser()
        }

        override suspend fun fetchTweets(): List<Tweet> {
            return super.fetchTweets()
        }
    }
    val tempMainViewModel = MainViewModel(tempRepo)
    MainScreen(tempMainViewModel)
}