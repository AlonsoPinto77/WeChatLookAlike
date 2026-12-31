package com.thoughtworks.moments.screen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.thoughtworks.moments.api.entry.Comment
import com.thoughtworks.moments.api.entry.Tweet
import com.thoughtworks.moments.api.entry.TweetImage
import com.thoughtworks.moments.api.entry.TweetSender
import com.thoughtworks.moments.ui.theme.OceanBlue
import com.thoughtworks.moments.ui.theme.SoftGray
import com.thoughtworks.moments.ui.theme.SolidBlack

@Composable
fun TweetItem(
    tweet: Tweet
) {
    val avatarSize = 60.dp
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(top = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.Start
        ) {
            AsyncImage(
                model = tweet.sender?.avatar,
                contentDescription = "Sender Avatar",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(avatarSize)
                    .clip(RoundedCornerShape(8.dp))

            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 4.dp)
                    .padding(start = 4.dp),
                verticalArrangement = Arrangement.Center

            ) {
                Text(
                    tweet.sender?.nick.orEmpty(),
                    style = TextStyle(
                        color = OceanBlue,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        platformStyle = PlatformTextStyle(includeFontPadding = false)
                    ),
                    maxLines = 1
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    tweet.content.orEmpty(),
                    style = TextStyle(
                        color = SolidBlack,
                        fontSize = 16.sp,
                        platformStyle = PlatformTextStyle(includeFontPadding = false)
                    )
                )
            }
            Spacer(modifier = Modifier.height(12.dp))

        }
        if (tweet.images.isNotEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                ImageGrid(tweet.images)
                if(tweet.comments.isNotEmpty()){
                    Spacer(modifier = Modifier.height(12.dp))
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 8.dp)
                            .background(
                                color = SoftGray,
                                shape = RoundedCornerShape(4.dp)
                            )
                            .padding(8.dp)
                    ){
                        tweet.comments.forEachIndexed { index, comment->
                            CommentRow(comment = comment)

                            if(index < tweet.comments.size - 1)
                                Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
    }

}

// TODO: Rework this to be more user friendly for different form factors
@Composable
private fun ImageGrid(
    imageUrl: List<TweetImage>,
) {
    if (imageUrl.isEmpty()) {
        return
    } else {
        val columns = when (imageUrl.size) {
            1 -> 1
            2 -> 2
            4 -> 2
            else -> 3
        }
        Grid(
            columns = columns,
            itemCount = imageUrl.size,
            verticalPadding = 4.dp,
            horizontalPadding = 4.dp,
            content = { index ->
                val singleImage = imageUrl.size == 1
                AsyncImage(
                    model = imageUrl[index].url,
                    contentDescription = null,
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(if (singleImage) 1.7f else 1f)
                        .fillMaxWidth(),
                    contentScale = ContentScale.Crop,
                )

            }
        )
    }
}

@Composable
private fun CommentRow(
    comment: Comment,
    avatarSize: Dp = 30.dp
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.Start
    ) {
        AsyncImage(
            model = comment.sender.avatar,
            contentDescription = "Comment Sender Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(avatarSize)
                .clip(RoundedCornerShape(8.dp))

        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 4.dp)
                .padding(start = 4.dp),
            verticalArrangement = Arrangement.Center

        ) {
            Text(
                comment.sender.nick,
                style = TextStyle(
                    color = OceanBlue,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                ),
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                comment.content.orEmpty(),
                style = TextStyle(
                    color = SolidBlack,
                    fontSize = 16.sp,
                    platformStyle = PlatformTextStyle(includeFontPadding = false)
                )
            )
        }
    }
}


@Preview
@Composable
fun TweetItemPreview() {
    val twtSender = TweetSender(
        nick = "nick",
        username = "username",
        avatar = "https://techops-recsys-lateral-hiring.github.io/moments-data/images/user/avatar/001.jpeg"
    )
    val twtImage = listOf(
        TweetImage(
            url = "https://techops-recsys-lateral-hiring.github.io/moments-data/images/tweets/001.jpeg"
        )
    )
    val twtComment = listOf(Comment(content = "some content", sender = twtSender))
    TweetItem(
        tweet = Tweet(
            content = "Some content",
            sender = twtSender,
            images = twtImage,
            comments = twtComment
        )
    )
}

@Preview(showSystemUi = true)
@Composable
fun ImageGridPreview() {
    val prevImages = listOf(
        "https://techops-recsys-lateral-hiring.github.io/moments-data/images/tweets/014.jpeg",
        "https://techops-recsys-lateral-hiring.github.io/moments-data/images/tweets/015.jpeg"
    )

    //ImageGrid(prevImages)
}