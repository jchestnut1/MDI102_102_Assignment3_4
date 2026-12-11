package com.example.mdi102_102_assignment3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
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
import com.example.mdi102_102_assignment3.ui.theme.MDI102_102_Assignment3Theme
import kotlin.toString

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
fun UserProfileScreen() {
    var user1 by remember {
        mutableStateOf(
            User(
                "John Doe",
                25,
                "11/01/2001",
                "Tampa, FL",
                "jchestnut1",
                true,
                0
            )
        )
    }

    //Challenge 3
    val friends = remember {
        mutableStateListOf("Paul", "Dave", "Eugene", "Sean", "Connor")
    }


    //Challenge 4
    var newUsername by remember {
        mutableStateOf(user1.username)
    }
    var newAge by remember {
        mutableStateOf(user1.age.toString())
    }
    var newFriendName by remember {
        mutableStateOf("")
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ){
        ProfileContent(
            user = user1,
            friends = friends,
            newUsername = newUsername,
            newAge = newAge,
            newFriendName = newFriendName,
            onUsernameChange = { newUsername = it},
            onAgeChange = { newAge = it },
            onFriendNameChange = { newFriendName = it}
        )
    }
}

@Composable
fun ProfileContent(
    user: User,
    friends: List<String>,
    newUsername: String,
    newAge: String,
    newFriendName: String,
    onUsernameChange: (String) -> Unit,
    onAgeChange: (String) -> Unit,
    onFriendNameChange: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ){
        UserProfileCard(user)

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = newUsername,
            onValueChange = onUsernameChange,
            label = { Text("Edit Username")},
            modifier = Modifier.fillMaxWidth()
        )

        //Challenge 6
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = newAge,
            onValueChange = onAgeChange,
            label = { Text("Edit Age")},
            modifier = Modifier.fillMaxWidth()
        )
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
                Text(text = user.fullName)
                Text(text = user.username)
                Spacer(modifier = Modifier.height(8.dp))

                //Challenge 5
                Text(text = "Age: ${user.age}")
                Text(text = "Birthday: ${user.birthday}")
                Text(text = "Address: ${user.birthday}")
                Text(text= "Verified: ${if (user.isVerified) "Yes" else "No"}")
                Text(text = "Likes: ${user.likesCount}")
                Text(text = "Age Group: ${user.getAgeGroup(user.age)}")
            }

    }
}


