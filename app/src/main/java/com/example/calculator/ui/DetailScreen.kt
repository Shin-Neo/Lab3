package com.example.calculator.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.model.*

private fun Context.safeStart(intent: Intent) {
    try {
        startActivity(intent)
    } catch (e: Exception) {
        Toast.makeText(this, "Không thể thực hiện thao tác này", Toast.LENGTH_SHORT).show()
    }
}

@Composable
fun DetailScreen(
    vm: CalculatorViewModel,
    id: Long,
    onBack: () -> Unit,
    onReuse: (Calculation) -> Unit
) {
    val c = LocalAppColors.current
    val context = LocalContext.current
    val item = vm.find(id)
    var confirm by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        containerColor = c.background,
        topBar = { AppHeader("Calculation Details", "DetailActivity", onBack = onBack) }
    ) { padding ->
        if (item == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Không tìm thấy phép tính", color = c.textSecondary)
            }
        } else {
            val style = item.operation.style(c.dark)
            val text = "${item.expression} = ${item.result.pretty()}"

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Column(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(c.accentSoft)
                        .padding(vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(item.expression, color = c.textSecondary, fontSize = 16.sp)
                    Text(
                        item.result.pretty(), color = c.onAccentSoft,
                        fontSize = 40.sp, fontWeight = FontWeight.Bold
                    )
                    Text("Calculation result", color = c.textSecondary, fontSize = 12.sp)
                }

                Spacer(Modifier.height(8.dp))
                InfoRow("First number", item.numberA.pretty())
                InfoRow("Second number", item.numberB.pretty())
                InfoRow("Operation", item.operation.title)
                InfoRow("Time", formatTime(item.timestamp))
                Spacer(Modifier.height(16.dp))

                SoftButton(
                    "Reuse Calculation", c.accent, Color.White,
                    onClick = { onReuse(item) }, modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                SoftButton(
                    "Share Result", c.accentSoft, c.onAccentSoft,
                    onClick = {
                        val send = Intent(Intent.ACTION_SEND)
                            .setType("text/plain")
                            .putExtra(Intent.EXTRA_TEXT, text)
                        context.safeStart(Intent.createChooser(send, "Share Result"))
                    },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))
                SoftButton(
                    "Delete Calculation", c.dangerBg, c.danger,
                    onClick = { confirm = true }, modifier = Modifier.fillMaxWidth()
                )
                TextButton(
                    onClick = {
                        val url = Uri.parse("https://developer.android.com/develop/ui/compose")
                        context.safeStart(Intent(Intent.ACTION_VIEW, url))
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) { Text("Open learning reference", color = c.accent) }
            }
        }
    }

    if (confirm) ConfirmDialog(
        "Xóa phép tính này?",
        { vm.delete(id); onBack() },
        { confirm = false }
    )
}