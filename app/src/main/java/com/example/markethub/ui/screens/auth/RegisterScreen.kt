package com.example.markethub.ui.screens.auth
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markethub.R
import com.example.markethub.models.AuthViewModel
import com.example.markethub.ui.theme.Orange22
import com.example.markethub.navigation.ROUT_LOGIN

@Composable
fun RegisterScreen(navController: NavController){

    Column(

        modifier = Modifier
            .paint(painter = painterResource(R.drawable.background), contentScale = ContentScale.FillBounds)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(text = "REGISTER",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp))

        Image(
            painter = painterResource(R.drawable.product),
            contentDescription = "product",
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))


        Text(text = "jOIN US AND START YOUR JOURNEY TODAY",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp))

        Spacer(modifier = Modifier.height(10.dp))

        var username by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmpassword by remember { mutableStateOf("") }

        OutlinedTextField(
            value = username,
            onValueChange = { username = it},
            modifier = Modifier.width(350.dp),
            leadingIcon = {Icon(imageVector = Icons.Default.Person,contentDescription = "") },
            label = { Text(text = "Enter Username")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange22,
                unfocusedBorderColor = Color.Blue,
                unfocusedLeadingIconColor = Color.Blue,
                focusedLeadingIconColor = Orange22

            )

        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it},
            modifier = Modifier.width(350.dp),
            leadingIcon = {Icon(imageVector = Icons.Default.Email,contentDescription = "") },
            label = { Text(text = "Enter email")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange22,
                unfocusedBorderColor = Color.Blue,
                unfocusedLeadingIconColor = Color.Blue,
                focusedLeadingIconColor = Orange22

            )
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it},
            modifier = Modifier.width(350.dp),
            leadingIcon = {Icon(imageVector = Icons.Default.Lock,contentDescription = "") },
            label = { Text(text = "Enter Password")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange22,
                unfocusedBorderColor = Color.Blue,
                unfocusedLeadingIconColor = Color.Blue,
                focusedLeadingIconColor = Orange22

            ),
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = confirmpassword,
            onValueChange = { confirmpassword = it},
            modifier = Modifier.width(350.dp),
            leadingIcon = {Icon(imageVector = Icons.Default.Lock,contentDescription = "") },
            label = { Text(text = "Enter Password")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Orange22,
                unfocusedBorderColor = Color.Blue,
                unfocusedLeadingIconColor = Color.Blue,
                focusedLeadingIconColor = Orange22

            ),
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(15.dp))

        val context = LocalContext.current
        val authViewModel = AuthViewModel(navController, context)

        Button(
            onClick = {
                authViewModel.signup(username, email, password,confirmpassword)

            },
            colors = ButtonDefaults.buttonColors(Orange22),
            shape = AbsoluteRoundedCornerShape(10.dp),
            modifier = Modifier.width(350.dp)
        ) {
            Text(text = "Register")

        }
        Spacer(modifier = Modifier.height(15.dp))
        TextButton(onClick = { navController.navigate(ROUT_LOGIN)}) {
            Text(text = "Already have an account, Login")
        }











    }


}
@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview(){

    RegisterScreen(rememberNavController())

}