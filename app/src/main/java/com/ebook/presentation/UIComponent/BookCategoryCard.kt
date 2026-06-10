package com.ebook.presentation.UIComponent

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import coil.compose.SubcomposeAsyncImage
import com.ebook.presentation.navigation.Routes
import com.ebook.presentation.navigation.toRouteString

@Composable
fun BookCategoryCard(
    imageUrl: String,
    category: String,
    navHostController: NavHostController
) {
    Card(
        modifier= Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {
                navHostController.navigate(Routes.BooksByCategory(category).toRouteString())
            }
    ){
        Column(
            modifier=Modifier.fillMaxWidth().padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)

        ){
            SubcomposeAsyncImage(
                model = imageUrl,
                contentDescription = null,
                modifier=Modifier.fillMaxWidth().weight(1f).clip(shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)),
                loading = {

                },
                error = {
                    Text(text="Error loading image")

                }

            )
            Spacer(modifier=Modifier.width(8.dp))
            Text(
                text = category,
                modifier=Modifier.padding(8.dp),
                fontSize = 18.sp,
                maxLines=3,
                overflow = TextOverflow.Ellipsis
            )
        }


    }

}