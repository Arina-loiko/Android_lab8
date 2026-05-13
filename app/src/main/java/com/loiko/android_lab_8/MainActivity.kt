package com.loiko.android_lab_8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.loiko.android_lab_8.data.Datasource
import com.loiko.android_lab_8.model.Anime
import com.loiko.android_lab_8.ui.theme.Android_lab_8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Android_lab_8Theme {
                AnimeCatalogApp()
            }
        }
    }
}

@Composable
fun AnimeCard(anime: Anime, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column {
            Image(
                painter = painterResource(anime.imageResourceId),
                contentDescription = stringResource(anime.titleResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(anime.titleResourceId),
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(8.dp)
            )
            Text(
                text = stringResource(anime.descriptionResourceId),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(start = 8.dp, end = 8.dp, bottom = 8.dp)
            )
        }
    }
}

@Composable
fun AnimeList(animeList: List<Anime>, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(animeList) { anime ->
            AnimeCard(
                anime = anime,
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun AnimeCatalogApp() {
    val animeList = Datasource().loadAnimeList()
    AnimeList(animeList = animeList)
}

@Preview(showBackground = true)
@Composable
fun AnimeCardPreview() {
    Android_lab_8Theme {
        AnimeCard(
            Anime(
                titleResourceId = R.string.anime1,
                descriptionResourceId = R.string.desc1,
                imageResourceId = R.drawable.anime1
            )
        )
    }
}
