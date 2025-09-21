package com.example.testing

import android.icu.text.NumberFormat
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.testing.ui.theme.TestingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TestingTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CostGasLayout()
                }
            }
        }
    }
}

@Composable
fun CostGasLayout() {
    var precioLitroEntrada by remember { mutableStateOf("") }
    var cantLitrosEntrada by remember { mutableStateOf("") }
    var propinaEntrada by remember { mutableStateOf("") }
    var incluirPropina by remember { mutableStateOf(false) }

    // Conversión segura de valores
    val precioLitro = precioLitroEntrada.toDoubleOrNull() ?: 0.0
    val cantLitros = cantLitrosEntrada.toDoubleOrNull() ?: 0.0
    val propina = if (incluirPropina) (propinaEntrada.toDoubleOrNull() ?: 0.0) else 0.0

    // Calcular monto total
    val total = precioLitro * cantLitros + propina

    // Interfaz gráfica
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.calcular_monto),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            EditNumberField(
                label = R.string.ingresa_gasolina,
                leadingIcon = R.drawable.money_gas,
                keyboardsOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                value = precioLitroEntrada,
                onValueChanged = { precioLitroEntrada = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            EditNumberField(
                label = R.string.litros,
                leadingIcon = R.drawable.gasolina,
                keyboardsOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                value = cantLitrosEntrada,
                onValueChanged = { cantLitrosEntrada = it }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Switch para activar propina
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("¿Desea dar propina?")
                Switch(
                    checked = incluirPropina,
                    onCheckedChange = { incluirPropina = it }
                )
            }

            if (incluirPropina) {
                EditNumberField(
                    label = R.string.propina,
                    leadingIcon = R.drawable.baseline_monetization_on_24,
                    keyboardsOptions = KeyboardOptions.Default.copy(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    value = propinaEntrada,
                    onValueChanged = { propinaEntrada = it }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Mostrar monto total formateado
            Text(
                text = stringResource(R.string.monto_total, NumberFormat.getCurrencyInstance().format(total)),
                style = MaterialTheme.typography.titleLarge,
                color = Color.Black
            )
        }
    }
}

@Composable
fun EditNumberField(
    @StringRes label: Int,
    @DrawableRes leadingIcon: Int,
    keyboardsOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        label = { Text(text = stringResource(id = label)) },
        value = value,
        singleLine = true,
        leadingIcon = { Icon(painter = painterResource(id = leadingIcon), contentDescription = null) },
        keyboardOptions = keyboardsOptions,
        modifier = modifier.fillMaxWidth(),
        onValueChange = onValueChanged
    )
}

@Preview(showBackground = true)
@Composable
fun CostGasLayoutPreview() {
    TestingTheme {
        CostGasLayout()
    }
}
