package com.example.superherob

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.google.gson.Gson

@Composable
fun SuperheroList(superheros: List<Superhero>,navController: NavController) {
    LazyColumn( //recyclerdan viewdan kurtulmak ve adaptor kullanmamak icin yaptım
        contentPadding = PaddingValues(5.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.primaryContainer)
    ){
        items(superheros) { //superhero -> diger alt.
            SuperheroRow(superhero = it, navController = navController)
        }
    }
}




@Composable
fun SuperheroRow(superhero: Superhero, navController: NavController) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .background(color = MaterialTheme.colorScheme.primaryContainer)
        .clickable {
            navController.navigate(
                "details_screen/${Gson().toJson(superhero)}" //argüman yollamak için
            )
        }
    ) {
        Text(
            superhero.name,
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier.padding(2.dp),
            fontWeight = FontWeight.Bold

        )

        Text(
            superhero.universe,
            style = MaterialTheme.typography.displaySmall,
            modifier = Modifier.padding(2.dp),
            fontWeight = FontWeight.Normal

        )
    }
}
@Preview(showBackground = true)
@Composable
fun SuperheroRowPreview() {
    val dummySuperhero = Superhero(
        name = "Deadpool",
        universe = "Marvel",
        image = R.drawable.deadpol
    )
    val navController = rememberNavController()
    SuperheroRow(superhero = dummySuperhero, navController = navController)
}
@Preview(showBackground = true)
@Composable
fun SuperheroListPreview() {
    val dummySuperheros = listOf(
        Superhero("Batman", "DC", R.drawable.batman1),
        Superhero("Deadpool", "Marvel", R.drawable.deadpol),
        Superhero("Iron Man", "Marvel", R.drawable.ironman)
    )
    val navController = rememberNavController()
    SuperheroList(superheros = dummySuperheros, navController = navController)
}