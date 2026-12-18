package com.example.calculator.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.model.*

@Composable
private fun NumberField(label: String, value: String, onChange: (String) -> Unit) {
    val c = LocalAppColors.current
    Column {
        Text(label, fontSize = 12.sp, color = c.textSecondary)
        Spacer(Modifier.height(4.dp))
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = c.card,
                unfocusedContainerColor = c.card,
                focusedBorderColor = c.accent,
                unfocusedBorderColor = c.inputBorder,
                focusedTextColor = c.textPrimary,
                unfocusedTextColor = c.textPrimary
            )
        )
    }
}

@Composable
fun CalculatorScreen(
    vm: CalculatorViewModel,
    onHistory: () -> Unit,
    onDetail: (Long) -> Unit
) {
    val c = LocalAppColors.current
    var a by rememberSaveable { mutableStateOf("") }
    var b by rememberSaveable { mutableStateOf("") }
    var op by rememberSaveable { mutableStateOf(Operation.ADD) }
    var result by rememberSaveable { mutableStateOf("") }
    var error by rememberSaveable { mutableStateOf("") }
    var showOps by rememberSaveable { mutableStateOf(false) }

    // Reuse: chỉ điền lại dữ liệu, không thêm bản ghi
    LaunchedEffect(vm.reuse) {
        vm.reuse?.let {
            a = it.numberA.pretty()
            b = it.numberB.pretty()
            op = it.operation
            result = ""
            error = ""
            vm.consumeReuse()
        }
    }

    Scaffold(
        containerColor = c.background,
        topBar = {
            AppHeader("Smart Calculator", "MainActivity") {
                Text("Dark", color = c.onHeader, fontSize = 12.sp)
                Spacer(Modifier.width(6.dp))
                Switch(checked = vm.darkMode, onCheckedChange = { vm.darkMode = it })
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item { NumberField("First number", a) { a = it } }
                item { NumberField("Second number", b) { b = it } }

                item {
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Operation.entries.forEach { item ->
                            val selected = item == op
                            Box(
                                Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (selected) c.accent else c.accentSoft)
                                    .clickable { op = item },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    item.symbol,
                                    color = if (selected) Color.White else c.onAccentSoft,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                item {
                    SoftButton(
                        text = "Calculate",
                        bg = c.accent,
                        fg = Color.White,
                        onClick = {
                            vm.calculate(a, b, op)
                                .onSuccess { result = it.pretty(); error = "" }
                                .onFailure { error = it.message.orEmpty(); result = "" }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                item {
                    Column(
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(c.accentSoft)
                            .padding(14.dp)
                    ) {
                        Text(
                            "RESULT", fontSize = 11.sp, fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp, color = c.onAccentSoft.copy(alpha = 0.8f)
                        )
                        if (error.isNotEmpty()) {
                            Text(error, color = c.danger, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        } else {
                            Text(
                                if (result.isEmpty()) "—" else result,
                                color = c.onAccentSoft, fontSize = 32.sp, fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                item {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Recent calculations", color = c.textPrimary,
                            fontSize = 16.sp, fontWeight = FontWeight.Bold
                        )
                        TextButton({ showOps = true }) { Text("Operations", color = c.accent) }
                    }
                }

                if (vm.history.isEmpty()) {
                    item { Text("Chưa có phép tính nào", color = c.textSecondary, fontSize = 14.sp) }
                }
                items(vm.history.take(5), key = { it.id }) { item ->
                    Text(
                        "${item.expression} = ${item.result.pretty()}",
                        color = c.textPrimary,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(c.card)
                            .clickable { onDetail(item.id) }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    )
                }
            }

            Row(
                Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SoftButton(
                    text = "Reset", bg = c.accentSoft, fg = c.onAccentSoft,
                    onClick = { a = ""; b = ""; op = Operation.ADD; result = ""; error = "" },
                    modifier = Modifier.weight(1f)
                )
                SoftButton(
                    text = "View History", bg = c.accent, fg = Color.White,
                    onClick = onHistory, modifier = Modifier.weight(1f)
                )
            }
        }
    }

    if (showOps) AlertDialog(
        onDismissRequest = { showOps = false },
        confirmButton = { TextButton({ showOps = false }) { Text("Close") } },
        title = { Text("Operations") },
        text = {
            LazyColumn(Modifier.heightIn(max = 300.dp)) {
                items(Operation.entries) { Text("${it.symbol}  ${it.title}", Modifier.padding(8.dp)) }
            }
        }
    )
}