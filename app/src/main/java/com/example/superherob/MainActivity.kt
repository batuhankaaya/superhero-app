package com.example.superherob

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.superherob.ui.theme.SuperHeroBTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.gson.Gson


class MainActivity : ComponentActivity() {

    private val superheroList = ArrayList<Superhero>()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController() //navigasyonu knotrol eden degisken
            SuperHeroBTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding))

                    NavHost(navController = navController,
                        startDestination = "list_screen") {

                        composable("list_screen") {
                            getData()
                            SuperheroList(superheros =  superheroList, navController = navController)
                        }

                        composable("details_screen/{superhero}",
                            arguments = listOf(
                                navArgument("superhero") {
                                    type = NavType.StringType
                                }
                            )) {

                            val superheroString = remember { //gson veriyo
                                it.arguments?.getString("superhero")
                            }

                            val selectedSuperHero = Gson().fromJson(superheroString,Superhero::class.java) //bu classa göre çevircek
                            //DetailScreen(superhero = Superhero("Aquaman","DC",R.drawable.aquman))
                            DetailScreen(superhero = selectedSuperHero)
                        }
                    }

                }
            }
        }
    }

    private fun getData() {
        val superman = Superhero("Superman","DC",R.drawable.superman4)
        val batman = Superhero("Batman","DC",R.drawable.batman1)
        val ironman = Superhero("İronman","Marvel",R.drawable.ironman)
        val aquaman = Superhero("Aquaman","DC",R.drawable.aquman)
        val deadpool = Superhero("Deadpool","Marvel",R.drawable.deadpol)


        superheroList.add(superman)
        superheroList.add(batman)
        superheroList.add(ironman)
        superheroList.add(aquaman)
        superheroList.add(deadpool)


    }
}







@Preview(showBackground = true)
@Composable
fun SuperheroPreview() {
    SuperHeroBTheme {
        DetailScreen(superhero = Superhero("Batman", "DC", R.drawable.batman1))

    }
}