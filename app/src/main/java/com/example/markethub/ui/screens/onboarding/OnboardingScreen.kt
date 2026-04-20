package com.example.markethub.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markethub.R
import com.example.markethub.ui.theme.Orange22
import com.navigation.ROUT_REGISTER

@Composable
fun OnboardingScreen(navController: NavController){

    Column(
        modifier = Modifier.paint(painter = painterResource(R.drawable.background), contentScale = ContentScale.FillBounds).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Image(
            painter = painterResource(R.drawable.product),
            contentDescription = "product",
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "WELCOME TO MARKETHUB",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Orange22,

        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Shop Smarter",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold

        )
        Text(
            text = "Everywhere you go",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "A successful ecommerce website combines intuitive design, smooth navigation, and robust platform features to enhance user experience and drive sales.",
            fontSize = 15.sp,
            textAlign = TextAlign.Center,
            fontFamily = FontFamily.Serif
        )
        Spacer(modifier = Modifier.height(15.dp))
        Button(
            onClick = {  navController.navigate(ROUT_REGISTER)  },
            colors = ButtonDefaults.buttonColors(Orange22),
            shape = AbsoluteRoundedCornerShape(10.dp),
            modifier = Modifier.width(350.dp)
        ) {
            Text(text = "Get Started")
            
        }













    }


}
@Preview(showBackground = true)
@Composable
fun OnboardingScreenPreview(){

    OnboardingScreen(rememberNavController())

}