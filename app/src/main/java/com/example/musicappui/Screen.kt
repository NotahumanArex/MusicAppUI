package com.example.musicappui

import android.graphics.drawable.Icon
import androidx.annotation.DrawableRes
sealed class Screen (val title: String,val route: String){
    sealed class BottomScreen(
        val bTitle: String,val bRoute: String,@DrawableRes val icon: Int
    ): Screen(bTitle,bRoute){
        object Home: BottomScreen("home","home",R.drawable.outline_music_video_24)
        object Library: BottomScreen("Library","Library",R.drawable.outline_library_music_24)
        object Browse: BottomScreen("Browse","Browse",R.drawable.outline_open_in_browser_24)
    }
     sealed class DrawerScreen(val dTitle: String,val dRoute: String,@DrawableRes val icon: Int)
         : Screen(dTitle,dRoute){
         object Account : DrawerScreen(
             "Account",
             "account",
             R.drawable.outline_account_box_24
         )
         object Subscription: DrawerScreen(
             "Subscription",
             "subscribe",
             R.drawable.outline_subscriptions_24
         )
         object AddAccount : DrawerScreen(
             "Add Account",
             "add_account",
             R.drawable.outline_person_add_24
         )
     }
}
val screensInBottom =listOf(Screen.BottomScreen.Home,
    Screen.BottomScreen.Library, Screen.BottomScreen.Browse)
val screensInDrawer=listOf(Screen.DrawerScreen.Account,
    Screen.DrawerScreen.Subscription, Screen.DrawerScreen.AddAccount)