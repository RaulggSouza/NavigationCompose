package com.example.navigationcompose.ui.composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_NO
import androidx.compose.ui.tooling.preview.AndroidUiModes.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.navigationcompose.ui.theme.NavigationComposeTheme

@Composable
fun ParameterScreen(
    navHostController: NavHostController,
    modifier: Modifier,
    currentValue: String
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var parameter by remember { mutableStateOf(currentValue) }
        OutlinedTextField(
            value = parameter,
            onValueChange = { parameter = it },
            label = { Text("Parameter") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
        )
        Button(
            onClick = {
//                navHostController.popBackStack()
//                navHostController.currentBackStackEntry?.savedStateHandle?.set("new_value", parameter)
                navHostController.previousBackStackEntry?.savedStateHandle?.set("new_value", parameter)
                navHostController.popBackStack()
            }
        ) {
            Text("Save and quit")
        }
    }
}

@Preview(uiMode = UI_MODE_NIGHT_YES)
@Preview(uiMode = UI_MODE_NIGHT_NO, showBackground = true)
@Composable
fun ParameterScreenPreview() {
    NavigationComposeTheme {
        ParameterScreen(rememberNavController(), modifier = Modifier, currentValue = "")
    }
}