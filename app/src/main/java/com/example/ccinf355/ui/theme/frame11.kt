package com.example.ccinf355.ui.theme



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview


// ECRAN CLIENTS
@Composable
fun ClientsScreen() {

    Scaffold(
        containerColor = White,

        // REUTILISATION DE LA BOTTOM NAVIGATION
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
                    text = "Clients",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // LISTE DES CLIENTS

            ClientCard(
                initial = "D",
                name = "Deliane",
                appointments = "3 rendez-vous"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ClientCard(
                initial = "A",
                name = "Awa N.",
                appointments = "2 rendez-vous"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ClientCard(
                initial = "P",
                name = "Paul M.",
                appointments = "1 rendez-vous"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ClientCard(
                initial = "S",
                name = "Sara K.",
                appointments = "4 rendez-vous"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ClientCard(
                initial = "J",
                name = "Jean T.",
                appointments = "1 rendez-vous"
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}


// CARTE CLIENT
@Composable
fun ClientCard(
    initial: String,
    name: String,
    appointments: String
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
        ),

        onClick = {}
    ) {

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            // CERCLE AVEC INITIAL
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        LightGreen,
                        CircleShape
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

            Spacer(modifier = Modifier.width(20.dp))

            // INFORMATIONS CLIENT
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = appointments,
                    fontSize = 16.sp,
                    color = GrayText
                )
            }

            // FLECHE
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = "Voir le client",
                tint = Color.Gray,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}


// PREVIEW
@Preview(showBackground = true)
@Composable
fun ClientsScreenPreview() {
    ClientsScreen()
}