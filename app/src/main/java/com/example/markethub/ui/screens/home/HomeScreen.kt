package com.example.markethub.ui.screens.home

import android.R.attr.contentDescription
import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.markethub.R
import com.example.markethub.ui.theme.Orange22

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController){

    Column(
        modifier = Modifier.paint(painter = painterResource(R.drawable.background), contentScale = ContentScale.FillBounds).fillMaxSize()

    ){
                //TopAppBar
        TopAppBar(
            title = { Text(text = "Home") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Orange22,   // Background color
                titleContentColor = Color.White,      // Title text color
                navigationIconContentColor = Color.White, // Icon color
                actionIconContentColor = Color.White // Action icons color
            ),
            navigationIcon = {
                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "menu"
                    )
                }
            }, actions = {
                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "menu"
                    )
                }

                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "menu"
                    )
                }

                IconButton(onClick = {}
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "menu"
                    )
                }
            },


        )//end TopAppBar

        Spacer(modifier = Modifier.height(10.dp))


//SearchBar
        var search: String by remember { mutableStateOf("") }
        TextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier.padding(30.dp, end = 30.dp).fillMaxWidth(),
            leadingIcon = {Icon(imageVector = Icons.Default.Search,contentDescription = "")},
            placeholder = { Text(text = "Search product category")}
        )

//End of SearchBar

        Spacer(modifier = Modifier.height(10.dp))


        Text(
            text = "Product Category",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(20.dp)

        )

        Spacer(modifier = Modifier.height(10.dp))

        //row
        Row(
            modifier = Modifier.padding(35.dp, vertical = 10.dp).horizontalScroll(
                rememberScrollState()
            )
        ) {
            Column() {
                Image(
                    painter = painterResource(R.drawable.electronics),
                    contentDescription = "electronics",
                    modifier = Modifier.size(150.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Electronics",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp))
            }

            Spacer(modifier = Modifier.width(10.dp))


            Column() {
                Image(
                    painter = painterResource(R.drawable.img),
                    contentDescription = "img",
                    modifier = Modifier.size(150.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "System",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp))
            }

        }
        //end row

        Row(
            modifier = Modifier.padding(35.dp, vertical = 10.dp).horizontalScroll(
                rememberScrollState()
            )
        ) {
            Column() {
                Image(
                    painter = painterResource(R.drawable.electronics),
                    contentDescription = "electronics",
                    modifier = Modifier.size(150.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "Electronics",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp))
            }

            Spacer(modifier = Modifier.width(10.dp))


            Column() {
                Image(
                    painter = painterResource(R.drawable.img),
                    contentDescription = "img",
                    modifier = Modifier.size(150.dp).clip(shape = RoundedCornerShape(20.dp)),
                    contentScale = ContentScale.Crop
                )
                Text(
                    text = "System",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(20.dp))
            }

        }
        //end rowk











     }

}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){

    HomeScreen(rememberNavController())

}