package com.example.c9_102_a3

import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.pm.ShortcutInfoCompat
import com.example.c9_102_a3.ui.theme.C9102A3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UserProfileScreen()
        }
    }
}

@Composable
fun UserProfileScreen(){

    var user1 by remember {
        mutableStateOf(
            User(
                fullName = "John Lennon",
                age = 85,
                birthday = "09/16/1985",
                userName = "trickRich",
                isVerified = true,
                likesCount = 0

            )
        )
    }
    val friends = remember {
        mutableStateListOf("Fred", "Velma", "Shaggy", "Daphne", "Scooby", "Ramon")
    }

    var newUsername by remember {mutableStateOf(user1.userName)}
    var newAge by remember {mutableStateOf(user1.age.toString())}
    var newFriendName by remember {mutableStateOf( "")}

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        ProfileContent(
            user = user1,
            friends = friends,
            newUserName = newUsername,
            newAge = newAge,
            newFriendName = newFriendName,
            onUserNameChange = { newUsername = it},
            onAgeChange = {newAge = it },
            onFriendNameChange = {newFriendName = it},
            onLike = {user1 = user1.copy(likesCount = user1.likesCount + 1)},
            onUpdateProfile = {
                val ageInt = newAge.toIntOrNull()
                if (ageInt != null) {
                    user1 = user1.updateProfile(newUsername, ageInt)
                }

            },
            onAddFriend = {
                user1.addFriend (friends, newFriendName)
                newFriendName = ""
            },
            onRemoveFreiend = {friendName -> user1.removeFriend(friends, friendName)},
            onResetLikes = { user1 = user1.copy(likesCount = 0)}


        ) {

    }
}

@Composable
fun ProfileContent(
    user: User,
    friends: List<String>,
    newUserName: String,
    newAge: String,
    newFriendName: String,
    onUserNameChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onFriendNameChange: (String) -> Unit,
    onLike: () -> Unit,
    onUpdateProfile:() -> Unit,
    onAddFriend: () -> Unit,
    onRemoveFriend: () -> Unit,
    onResetLikes: () -> Unit
)
{
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        UserProfileCard(user)
    }
}


}

@Composable
fun UserProfileCard(user: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)

    ){
        Column(
            modifier = Modifier.padding(16.dp)
        ){
            Text(text = "${user.fullName}")
            Text(text= "${user.userName}")

            Text(text = "Age: $user.age",
                modifier = Modifier.padding(5.dp))
            Text(text = "Age Group: ${user.getAgeGroup(user.age)}",
                modifier = Modifier.padding(5.dp))
            Text(text = "Birthday: $user.birthday",
                modifier = Modifier.padding(5.dp))
            Text(text = "Verified: ${if (user.isVerified) "Yes" else "No"}",
                modifier = Modifier.padding(5.dp))
            Text(text = "Likes: $user.likesCount",
                modifier = Modifier.padding(5.dp))
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}