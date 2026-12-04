package com.example.ccinf355.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// C




// ECRAN PRINCIPAL
@Composable
fun DashboardScreen() {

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

            // EN-TETE
            Header()

            Spacer(modifier = Modifier.height(35.dp))

            // STATISTIQUES
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                StatCard(
                    number = "3",
                    title = "Aujourd'hui",
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    number = "2",
                    title = "En attente",
                    modifier = Modifier.weight(1f)
                )

                StatCard(
                    number = "5",
                    title = "Styles",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // ACTIONS RAPIDES
            Text(
                text = "Actions rapides",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(18.dp))

            // PREMIERE LIGNE
            Row(
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {

                ActionCard(
                    icon = Icons.Outlined.Add,
                    title = "Ajouter un style",
                    modifier = Modifier.weight(1f)
                )

                ActionCard(
                    icon = Icons.Outlined.List,
                    title = "Tous les RDV",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(15.dp))

            // DEUXIEME LIGNE
            Row(
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {

                ActionCard(
                    icon = Icons.Outlined.PeopleAlt,
                    title = "Clients",
                    modifier = Modifier.weight(1f)
                )

                ActionCard(
                    icon = Icons.Outlined.Schedule,
                    title = "Horaires",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            // PROCHAINS RENDEZ-VOUS
            Text(
                text = "Prochains rendez-vous",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )

            Spacer(modifier = Modifier.height(18.dp))

            // RENDEZ-VOUS 1
            AppointmentCard(
                initial = "D",
                client = "Deliane",
                service = "Coupe femme",
                date = "Lun 23 nov. 10:30",
                status = "Confirmé",
                statusColor = Color(0xFFDFF3E7),
                textColor = Green
            )

            Spacer(modifier = Modifier.height(15.dp))

            // RENDEZ-VOUS 2
            AppointmentCard(
                initial = "P",
                client = "Paul M.",
                service = "Coloration",
                date = "Lun 23 nov. 11:15",
                status = "En attente",
                statusColor = Color(0xFFFFF0CF),
                textColor = Color(0xFF9A6A16)
            )

            Spacer(modifier = Modifier.height(25.dp))
        }
    }
}

// EN-TETE
@Composable
fun Header() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // LOGO
        Box(
            modifier = Modifier
                .size(75.dp)
                .background(
                    LightGreen,
                    RoundedCornerShape(50.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "G",
                color = Green,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(15.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = "Espace gérant",
                fontSize = 17.sp,
                color = GrayText
            )

            Text(
                text = "Salon Bootit Beauté",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        }

        // BOUTON DE DECONNEXION
        IconButton(
            onClick = {},
            modifier = Modifier
                .size(65.dp)
                .background(
                    LightGreen,
                    RoundedCornerShape(18.dp)
                )
        ) {

            Icon(
                imageVector = Icons.Outlined.Logout,
                contentDescription = "Déconnexion",
                tint = Green,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

// CARTE STATISTIQUE
@Composable
fun StatCard(
    number: String,
    title: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = White
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            Color(0xFFF0F0F0)
        )
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = number,
                fontSize = 31.sp,
                fontWeight = FontWeight.Bold,
                color = Green
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = title,
                fontSize = 14.sp,
                color = GrayText
            )
        }
    }
}

// CARTE ACTION RAPIDE
@Composable
fun ActionCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    modifier: Modifier = Modifier
) {

    Card(
        modifier = modifier.height(90.dp),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = LightGreen
        ),
        onClick = {}
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Green,
                modifier = Modifier
                    .size(25.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText
            )
        }
    }
}

// CARTE RENDEZ-VOUS
@Composable
fun AppointmentCard(
    initial: String,
    client: String,
    service: String,
    date: String,
    status: String,
    statusColor: Color,
    textColor: Color
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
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
                    .size(60.dp)
                    .background(
                        LightGreen,
                        RoundedCornerShape(50.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = initial,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )
            }

            Spacer(modifier = Modifier.width(15.dp))

            // INFORMATIONS CLIENT
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = client,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Text(
                    text = service,
                    fontSize = 14.sp,
                    color = GrayText
                )

                Text(
                    text = date,
                    fontSize = 14.sp,
                    color = GrayText
                )
            }

            // STATUT
            Box(
                modifier = Modifier
                    .background(
                        statusColor,
                        RoundedCornerShape(12.dp)
                    )
                    .padding(
                        horizontal = 10.dp,
                        vertical = 8.dp
                    )
            ) {

                Text(
                    text = status,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun visuelbord(){
    DashboardScreen()


}



