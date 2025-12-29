package com.example.unitconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.unitconverter.ui.theme.UnitConverterTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UnitConverterApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UnitConverterTheme {
        Greeting("Android")
    }
}

fun convertUnits(input: String, conversionFactor: Double, oConversionFactor: Double): String {

    val inputVal: Double = input.toDoubleOrNull() ?: 0.0
    val outputVal: Double = (inputVal * conversionFactor * 100.0 / oConversionFactor).roundToInt() / 100.0

    return outputVal.toString()
}

@Composable
fun UnitConverterApp(modifier: Modifier = Modifier) {

    var inputValue by remember { mutableStateOf("") }
    var outputValue by remember { mutableStateOf("0") }
    var inputUnit by remember { mutableStateOf("Meter") }
    var outputUnit by remember { mutableStateOf("Meter") }
    var iExpanded by remember { mutableStateOf(false) }
    var oExpanded by remember { mutableStateOf(false) }
    val conversionFactor = remember { mutableDoubleStateOf(1.0) }
    val oConversionFactor = remember { mutableDoubleStateOf(1.0) }

    Column(
        Modifier
            .fillMaxSize(), Arrangement.Center, Alignment.CenterHorizontally
    ) {
        Text("Unit Converter", style = TextStyle(fontSize = MaterialTheme.typography.headlineLarge.fontSize, fontFamily = FontFamily.Monospace, color = MaterialTheme.colorScheme.primary))
        Spacer(Modifier.padding(16.dp))
        OutlinedTextField(
            inputValue,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = {
                inputValue = it
                iExpanded = false
                outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
            },
            placeholder = { Text("Enter a value") },
        )
        Spacer(Modifier.padding(8.dp))
        Row(
            Modifier
                .fillMaxWidth()
                .padding(8.dp), Arrangement.SpaceEvenly
        ) {
            Box() {
                Button(onClick = {
                    iExpanded = !iExpanded
                }
                ) {
                    Text(inputUnit)
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = ""
                    )
                }
                DropdownMenu(expanded = iExpanded, onDismissRequest = {
                    iExpanded = false
                }) {
                    DropdownMenuItem({ Text("Centimeters") }, onClick = {
                        inputUnit = "Centimeters"
                        conversionFactor.doubleValue = 0.01
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        iExpanded = false
                    })
                    DropdownMenuItem({ Text("Meters") }, onClick = {
                        inputUnit = "Meters"
                        conversionFactor.doubleValue = 1.0
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        iExpanded = false
                    })
                    DropdownMenuItem({ Text("Feet") }, onClick = {
                        inputUnit = "Feet"
                        conversionFactor.doubleValue = 0.3048
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        iExpanded = false
                    })
                    DropdownMenuItem({ Text("Millimeters") }, onClick = {
                        inputUnit = "Millimeters"
                        conversionFactor.doubleValue = 0.001
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        iExpanded = false
                    })
                }
            }
            Box() {
                Button(onClick = {
                    oExpanded = !oExpanded
                }
                ) {
                    Text(outputUnit)
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = ""
                    )
                }
                DropdownMenu(expanded = oExpanded, onDismissRequest = {
                    oExpanded = false
                }) {
                    DropdownMenuItem({ Text("Centimeters") }, onClick = {
                        outputUnit = "Centimeters"
                        oConversionFactor.doubleValue = 0.01
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        oExpanded = false
                    })
                    DropdownMenuItem({ Text("Meters") }, onClick = {
                        outputUnit = "Meters"
                        oConversionFactor.doubleValue = 1.0
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        oExpanded = false
                    })
                    DropdownMenuItem({ Text("Feet") }, onClick = {
                        outputUnit = "Feet"
                        oConversionFactor.doubleValue = 0.3048
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        oExpanded = false

                    })
                    DropdownMenuItem({ Text("Millimeters") }, onClick = {
                        outputUnit = "Millimeters"
                        oConversionFactor.doubleValue = 0.001
                        outputValue = convertUnits(inputValue, conversionFactor.doubleValue, oConversionFactor.doubleValue)
                        oExpanded = false
                    })
                }
            }
        }
        Spacer(Modifier.padding(8.dp))
        Text("Result : $outputValue", style = MaterialTheme.typography.headlineMedium)
    }

}

@Preview(showBackground = true)
@Composable
fun UnitConverterAppPreview() {
    UnitConverterTheme {
        UnitConverterApp()
    }
}