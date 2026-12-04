package com.example.ccinf355.ui.theme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.ccinf355.ui.theme.*


// MODELE RENDEZ-VOUS
data class RendezVous(
    val initial: String,
    val client: String,
    val prestation: String,
    val date: String,
    val heure: String,
    val statut: String
)

// LISTE DES RENDEZ-VOUS
val rendezVousList = listOf(

    RendezVous(
        "D", "Deliane",
        "Coupe femme", "Lun 23 nov.",
        "10:30", "Confirmé"
    ),

    RendezVous(
        "P", "Paul M.",
        "Coloration", "Lun 23 nov.",
        "11:15", "En attente"
    ),

    RendezVous(
        "S", "Sara K.",
        "Brushing", "Lun 23 nov.",
        "14:00", "Confirmé"
    ),

    RendezVous(
        "A", "Awa N.",
        "Coupe femme", "Mar 24 nov.",
        "09:00", "En attente"
    ),

    RendezVous(
        "J", "Jean T.",
        "Coupe homme", "Mar 24 nov.",
        "15:30", "Annulé"
    )
)


// ECRAN PRINCIPAL
@Composable
fun RendezVousScreen() {

    var selectedFilter by remember {
        mutableStateOf("Tous")
    }

    // FILTRAGE DES RENDEZ-VOUS
    val filteredList = when (selectedFilter) {

        "En attente" -> rendezVousList.filter {
            it.statut == "En attente"
        }

        "Confirmés" -> rendezVousList.filter {
            it.statut == "Confirmé"
        }

        "Annulés" -> rendezVousList.filter {
            it.statut == "Annulé"
        }

        else -> rendezVousList
    }

    Scaffold(
        containerColor = White,

        bottomBar = {
            BottomNavigation()
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(25.dp))

            // TITRE
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(
                    onClick = {},
                    modifier = Modifier
                        .size(55.dp)
                        .background(
                            LightGreen,
                            RoundedCornerShape(15.dp)
                        )
                ) {

                    Icon(
                        imageVector = Icons.Outlined.ArrowBack,
                        contentDescription = "Retour",
                        tint = Green
                    )
                }

                Spacer(modifier = Modifier.width(18.dp))

                Text(
                    text = "Rendez-vous",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // FILTRES
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                FilterButton(
                    title = "Tous",
                    selected = selectedFilter == "Tous",
                    onClick = {
                        selectedFilter = "Tous"
                    }
                )

                FilterButton(
                    title = "En attente",
                    selected = selectedFilter == "En attente",
                    onClick = {
                        selectedFilter = "En attente"
                    }
                )

                FilterButton(
                    title = "Confirmés",
                    selected = selectedFilter == "Confirmés",
                    onClick = {
                        selectedFilter = "Confirmés"
                    }
                )

                FilterButton(
                    title = "Annulés",
                    selected = selectedFilter == "Annulés",
                    onClick = {
                        selectedFilter = "Annulés"
                    }
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // AFFICHAGE DES RENDEZ-VOUS
            filteredList.forEach { rendezVous ->

                RendezVousCard(
                    rendezVous = rendezVous
                )

                Spacer(modifier = Modifier.height(18.dp))
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}


// BOUTONS DE FILTRE
@Composable
fun FilterButton(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,

        modifier = Modifier.height(48.dp),

        shape = RoundedCornerShape(30.dp),

        contentPadding = PaddingValues(
            horizontal = 12.dp,
            vertical = 8.dp
        ),

        colors = ButtonDefaults.buttonColors(

            containerColor = if (selected)
                Green else LightGreen,

            contentColor = if (selected)
                White else Green
        )

    ) {

        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}


// CARTE RENDEZ-VOUS
@Composable
fun RendezVousCard(
    rendezVous: RendezVous
) {

    val statusColor = when (rendezVous.statut) {

        "Confirmé" -> GreenStatus

        "En attente" -> YellowStatus

        "Annulé" -> Color(0xFFFCE4E4)

        else -> LightGreen
    }

    val textColor = when (rendezVous.statut) {

        "Confirmé" -> Green

        "En attente" -> Color(0xFF9A6A16)

        "Annulé" -> Color(0xFFC62828)

        else -> DarkText
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp),

        shape = RoundedCornerShape(23.dp),

        colors = CardDefaults.cardColors(
            containerColor = White
        ),

        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFFF0F0F0)
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 15.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // INITIAL DU CLIENT
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .background(
                        LightGreen,
                        CircleShape
                    ),

                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = rendezVous.initial,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )
            }

            Spacer(modifier = Modifier.width(15.dp))

            // INFORMATIONS
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = rendezVous.client,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = "${rendezVous.prestation} · ${rendezVous.date}",
                    fontSize = 14.sp,
                    color = GrayText
                )

                Text(
                    text = rendezVous.heure,
                    fontSize = 14.sp,
                    color = GrayText
                )
            }

            Spacer(modifier = Modifier.width(5.dp))

            // STATUT
            Box(
                modifier = Modifier
                    .background(
                        statusColor,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(
                        horizontal = 9.dp,
                        vertical = 8.dp
                    )
            ) {

                Text(
                    text = rendezVous.statut,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            }
        }
    }
}


// PREVIEW
@Preview(showBackground = true)
@Composable
fun RendezVousScreenPreview() {
    RendezVousScreen()
}