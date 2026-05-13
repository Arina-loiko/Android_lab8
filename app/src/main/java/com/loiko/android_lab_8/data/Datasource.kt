package com.loiko.android_lab_8.data

import com.loiko.android_lab_8.R
import com.loiko.android_lab_8.model.Anime

class Datasource {
    fun loadAnimeList(): List<Anime> {
        return listOf(
            Anime(R.string.anime1, R.string.desc1, R.drawable.anime1),
            Anime(R.string.anime2, R.string.desc2, R.drawable.anime2),
            Anime(R.string.anime3, R.string.desc3, R.drawable.anime3),
            Anime(R.string.anime4, R.string.desc4, R.drawable.anime4),
            Anime(R.string.anime5, R.string.desc5, R.drawable.anime5),
            Anime(R.string.anime6, R.string.desc6, R.drawable.anime6),
            Anime(R.string.anime7, R.string.desc7, R.drawable.anime7),
            Anime(R.string.anime8, R.string.desc8, R.drawable.anime8),
            Anime(R.string.anime9, R.string.desc9, R.drawable.anime9),
            Anime(R.string.anime10, R.string.desc10, R.drawable.anime10)
        )
    }
}
