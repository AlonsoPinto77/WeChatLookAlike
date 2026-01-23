package com.thoughtworks.moments

import app.cash.turbine.test
import com.thoughtworks.moments.api.MomentRepository
import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.TweetSender
import com.thoughtworks.moments.api.entry.User
import com.thoughtworks.moments.viewmodels.MainScreenState
import com.thoughtworks.moments.viewmodels.MainViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class MainViewModelTest {

    @get:Rule
    val coroutineTestRule = CoroutineTestRule()

    private val testDispatcher: TestDispatcher = StandardTestDispatcher()
    private val testUser = User(
        username = "some user",
        nick = "nick",
        avatar = "avatar",
        profileImage = "https://user-images.githubusercontent.com/61306682/131655537-43e4ab0b-29f0-456d-bf2a-0fcf3de0ba2c.jpg"
    )
    private val testTweet = Tweet(
        content = "content",
        sender = TweetSender(
            nick = "SndNick",
            username = "senderName",
            avatar = "https://user-images.githubusercontent.com/61306682/131655537.jpg"
        ),
        images = emptyList(),
        comments = emptyList()
    )

    private val testSender = TweetSender(
        nick = "sender nick",
        username = "sender username",
        avatar = "sender avatar"
    )
    private val tweets = (1..15).map {
        testTweet
    }
    private val repository: MomentRepository = mockk() {
        coEvery {
            fetchTweets()
        } returns tweets
        coEvery {
            fetchUser()
        } returns testUser
    }

    private val mainViewModel by lazy {
        MainViewModel(repository)
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @Test
    fun initialize_tweets_with_empty_list() = runTest {
        mainViewModel.tweets.test {
            Assert.assertEquals(emptyList<Tweet>(), awaitItem())
            cancelAndConsumeRemainingEvents()
        }
    }


    // TODO : Fix this test
    @Test
    fun fetch_tweets_on_initialization() = runTest {

        val expected = tweets.subList(0, 5)

        mainViewModel.tweetsState.test {
            assert(awaitItem() is MainScreenState.Loading)

            mainViewModel.initialize()

            advanceUntilIdle()
            val success = awaitItem() as MainScreenState.Success

            Assert.assertEquals(expected, success.data)
        }
    }


    @Test
    fun load_more_tweets_add_5_more_items() = runTest {
        /*mainViewModel.tweets.test {
            // TODO : Complete this test before coding for pagination
        }*/
    }
}