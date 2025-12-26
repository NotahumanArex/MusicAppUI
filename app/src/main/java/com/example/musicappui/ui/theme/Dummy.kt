package com.example.musicappui.ui.theme

import androidx.annotation.DrawableRes
import com.example.musicappui.R


data class Lib(@DrawableRes val icon: Int,val name: String)

    val liabraries=listOf<Lib>(

        Lib(R.drawable.ic_launcher_background,"playlist"),
                Lib(R.drawable.outline_artist_24,"Artist"),
                  Lib(R.drawable.outline_album_24,"Album"),
                Lib(R.drawable.outline_music_note_24,"songs"),
                    Lib(R.drawable.outline_genres_24,"Genre")


    )
    

