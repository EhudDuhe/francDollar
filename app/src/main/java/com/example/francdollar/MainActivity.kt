package com.example.francdollar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.francdollar.ui.theme.FrancDollarTheme


const val TAUX_ECHANGE = 2314.82

fun convertirCdfEnUsd(montant: Double): Double = montant / TAUX_ECHANGE
fun convertirUsdEnCdf(montant: Double): Double = montant * TAUX_ECHANGE

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FrancDollarTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ConvertisseurScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ConvertisseurScreen(modifier: Modifier = Modifier) {
    var montantSaisi by remember { mutableStateOf("") }
    var resultat by remember { mutableDoubleStateOf(0.0) }
    var estUsdVersCdf by remember { mutableStateOf(false) }

    val montantDouble = montantSaisi.toDoubleOrNull() ?: 0.0

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Convertisseur de Devises",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Spacer(modifier = Modifier.height(16.dp))


        ChampMontant(
            valeur = montantSaisi,
            onValeurChange = { montantSaisi = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            BoutonConversion(libelle = "CDF vers USD") {
                estUsdVersCdf = false
                resultat = convertirCdfEnUsd(montantDouble)
            }
            BoutonConversion(libelle = "USD vers CDF") {
                estUsdVersCdf = true
                resultat = convertirUsdEnCdf(montantDouble)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        AffichageResultat(
            valeur = resultat,
            unite = if (estUsdVersCdf) "CDF" else "USD"
        )
    }
}


@Composable
fun ChampMontant(valeur: String, onValeurChange: (String) -> Unit) {
    OutlinedTextField(
        value = valeur,
        onValueChange = onValeurChange,
        label = { Text("Entrez le montant") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BoutonConversion(libelle: String, onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text(text = libelle)
    }
}

@Composable
fun AffichageResultat(valeur: Double, unite: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Text(
            text = "Résultat : %.2f %s".format(valeur, unite),
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ConvertisseurPreview() {
    FrancDollarTheme {
        ConvertisseurScreen()
    }
}
