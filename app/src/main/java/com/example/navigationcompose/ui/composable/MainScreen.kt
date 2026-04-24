package com.example.navigationcompose.ui.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.navigationcompose.Screen
import com.example.navigationcompose.ui.theme.NavigationComposeTheme

@Composable
fun MainScreen(navHostController: NavHostController, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var parameter by remember { mutableStateOf("Not set yet!") }
        navHostController.currentBackStackEntry?.savedStateHandle?.get<String>("new_value")?.let {
            parameter = it
        }
        Text(
            text = parameter,
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        )
        Button(
            onClick = {
                navHostController.navigate(Screen.Parameter.route + "?current=${parameter}")
            }
        ) {
            Text("Set parameter")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    NavigationComposeTheme {
        MainScreen(navHostController = rememberNavController())
    }
}