package com.thoughtworks.moments

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performScrollToIndex
import com.thoughtworks.moments.api.MomentRepository
import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.TweetSender
import com.thoughtworks.moments.api.entry.User
import com.thoughtworks.moments.screen.MainScreen
import com.thoughtworks.moments.viewmodels.MainViewModel
import org.junit.Rule
import org.junit.Test

class MainScreenUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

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

    private val mainViewModel = MainViewModel(MomentRepository())

    @Test
    fun displayFirstFiveTweets() {
        composeTestRule.setContent {
            MainScreen(mainViewModel = mainViewModel)
        }

        composeTestRule.onNodeWithText("Cheng Yao").assertIsDisplayed()
        composeTestRule.onNodeWithText("First post!").assertIsDisplayed()

        composeTestRule.onNodeWithText("Xin Ge").assertIsDisplayed()

        composeTestRule.onNodeWithText("Yang Luo").assertIsDisplayed()

        composeTestRule.onNodeWithText("Jianing Zheng").assertIsDisplayed()

        composeTestRule.onNodeWithText("Wei Fan").assertIsDisplayed()

        // TODO: could we test correct image is displayed?
    }

    @Test
    fun displayUserHeader() {
        // TODO: Complete this test
    }

    @Test
    fun loadMoreTweetsWhenScrollingDOwn() {
        // TODO: Complete this test
        composeTestRule.onNodeWithTag("").performScrollToIndex(4)
    }
}