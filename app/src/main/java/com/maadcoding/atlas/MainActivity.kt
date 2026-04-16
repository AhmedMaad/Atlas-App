package com.maadcoding.atlas

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import com.maadcoding.atlas.data.DataSource
import com.maadcoding.atlas.model.Country
import com.maadcoding.atlas.ui.theme.AtlasTheme
import com.maadcoding.atlas.ui.theme.SmokedSteel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtlasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CountriesList(
                        countries = DataSource().getCountriesData(),
                        modifier = Modifier
                            .paint(
                                painter = painterResource(R.drawable.background),
                                contentScale = ContentScale.Crop
                            )
                            .padding(innerPadding)

                    )
                }
            }
        }
    }
}

@Composable
fun CountriesList(countries: List<Country>, modifier: Modifier = Modifier) {

    val configuration = LocalConfiguration.current

    if (configuration.orientation == Configuration.ORIENTATION_PORTRAIT)
        LazyColumn(modifier = modifier.padding(horizontal = 16.dp)) {
            items(countries) { country ->
                CountryListItem(country)
            }
        }
    else
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = modifier.padding(horizontal = 16.dp),
        ) {
            items(countries) { country ->
                CountryListItem(country)
            }
        }
}


@Composable
fun CountryListItem(country: Country, modifier: Modifier = Modifier) {

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clickable {
                val coordinates = "geo:${country.latitude},${country.longitude}?z=4".toUri()
                val i = Intent(Intent.ACTION_VIEW, coordinates)
                context.startActivity(i)
            }
    ) {
        Image(
            painter = painterResource(R.drawable.card),
            contentDescription = null,
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .matchParentSize()
                .padding(top = 16.dp)
        ) {
            Image(
                painter = painterResource(country.flag),
                contentDescription = stringResource(R.string.flag_name, country.name),
                modifier = Modifier
                    .size(width = 140.dp, height = 90.dp)
            )
            Text(
                text = stringResource(country.name),
                fontSize = 48.sp,
                color = SmokedSteel,
                fontFamily = FontFamily(Font(R.font.handodle)),
                modifier = Modifier
                    .padding(top = 8.dp)
            )
        }
    }
}

@Preview(
    device = "spec:width=411dp,height=891dp,orientation=landscape", showSystemUi = true,
    name = "mob_land"
)
@Preview(device = "spec:width=411dp,height=891dp", showSystemUi = true, name = "mob_portrait")
@Composable
private fun CountriesListPreview() {
    CountriesList(DataSource().getCountriesData())
}

@Preview
@Composable
private fun CountryListItemPreview() {
    CountryListItem(DataSource().getCountriesData().first())
}