package com.example.ccinf355.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ContentCut
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.PeopleAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// BARRE DE NAVIGATION
@Composable
fun BottomNavigation() {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(85.dp)
            .background(White),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {

        NavigationItem(
            icon = Icons.Outlined.Home,
            label = "Accueil",
            selected = true
        )

        NavigationItem(
            icon = Icons.Outlined.Menu,
            label = "RDV",
            selected = false
        )

        NavigationItem(
            icon = Icons.Outlined.ContentCut,
            label = "Styles",
            selected = false
        )

        NavigationItem(
            icon = Icons.Outlined.PeopleAlt,
            label = "Clients",
            selected = false
        )
    }
}
// ELEMENT DE NAVIGATION
@Composable
fun NavigationItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    selected: Boolean
) {

    val color = if (selected) Green else Color.DarkGray

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .width(65.dp)
                .height(38.dp)
                .background(
                    if (selected) LightGreen else Color.Transparent,
                    RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = color,
                modifier = Modifier.size(27.dp)
            )
        }

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (selected)
                FontWeight.Bold else FontWeight.Normal,
            color = color
        )
    }
}