package com.example.ccinf355.ui.theme


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState




@Composable
fun StylesScreen() {

    Scaffold(
        containerColor = Background,
        bottomBar = {
            BottomNavigation()
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
                .verticalScroll(rememberScrollState())
        ) {

            Spacer(modifier = Modifier.height(12.dp))

            // En-tête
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
                        Icons.Outlined.ArrowBack,
                        contentDescription = "Retour",
                        tint = Green
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "Styles et prestations",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Liste des prestations
            ServiceCard(
                name = "Coupe femme",
                duration = "45 min",
                price = "5 000 FCFA",
                emoji = "👩🏽‍🦱"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ServiceCard(
                name = "Coupe homme",
                duration = "30 min",
                price = "3 000 FCFA",
                emoji = "👨🏽‍🦱"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ServiceCard(
                name = "Coloration",
                duration = "1 h 30",
                price = "15 000 FCFA",
                emoji = "💇🏽‍♀️"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ServiceCard(
                name = "Brushing",
                duration = "30 min",
                price = "4 000 FCFA",
                emoji = "💨"
            )

            Spacer(modifier = Modifier.height(18.dp))

            ServiceCard(
                name = "Soin profond",
                duration = "40 min",
                price = "6 000 FCFA",
                emoji = "🧴"
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Bouton ajouter
            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(18.dp)
            ) {

                Icon(
                    Icons.Outlined.Add,
                    contentDescription = null,
                    tint = Color.White
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Ajouter un style",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// CARTE D'UNE PRESTATION
@Composable
fun ServiceCard(
    name: String,
    duration: String,
    price: String,
    emoji: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(88.dp),
        shape = RoundedCornerShape(23.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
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

            // Illustration
            Box(
                modifier = Modifier
                    .size(65.dp)
                    .background(
                        LightGreen,
                        RoundedCornerShape(20.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = emoji,
                    fontSize = 39.sp
                )
            }

            Spacer(modifier = Modifier.width(15.dp))

            // Informations
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = name,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkText
                )

                Spacer(modifier = Modifier.height(3.dp))

                Text(
                    text = "$duration · $price",
                    fontSize = 15.sp,
                    color = GrayText
                )
            }

            // Bouton modifier
            IconButton(
                onClick = {},
                modifier = Modifier
                    .size(55.dp)
                    .background(
                        LightGreen,
                        RoundedCornerShape(16.dp)
                    )
            ) {

                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = "Modifier",
                    tint = Green,
                    modifier = Modifier.size(25.dp)
                )
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun visuel(){
     StylesScreen ()


}