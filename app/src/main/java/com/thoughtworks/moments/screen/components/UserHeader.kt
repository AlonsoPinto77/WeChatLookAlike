package com.thoughtworks.moments.screen.components


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.thoughtworks.moments.api.entry.User
import com.thoughtworks.moments.ui.theme.SolidWhite

@Composable
fun UserHeader(user: User) {
    val profImgHeight = 200.dp
    val avatarSize = 150.dp

    val avatarSupPos = avatarSize/2
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        // TODO: Load user image here
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(user.profileImage)
                .build(),
            contentScale = ContentScale.Crop,
            contentDescription = "Profile Image",
            modifier = Modifier
                .fillMaxWidth()
                .height(profImgHeight)
        )
        Text(
            text = user.username ?: "Usuario",
            style = TextStyle(
                color = SolidWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    bottom = 16.dp,
                    end = avatarSize - 16.dp
                )
        )

        AsyncImage(
            model = user.avatar,
            contentDescription = "User Avatar",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(avatarSize)
                .align(Alignment.BottomEnd)
                .padding(8.dp, end = 2.dp)
                .offset(y= avatarSupPos - 24.dp )
                .clip(RoundedCornerShape(8.dp))
        )
    }
}

@Preview
@Composable
fun UserHeaderPreview() {
    // TODO: Can we have a preview for a sample image?
    UserHeader(
        user = User(
            username = "John Doe", nick = "nick",
            avatar = "https://techops-recsys-lateral-hiring.github.io/moments-data/images/user/avatar/001.jpeg",
            profileImage = "https://techops-recsys-lateral-hiring.github.io/moments-data/images/user/profile-image.jpeg"
        )
    )
}