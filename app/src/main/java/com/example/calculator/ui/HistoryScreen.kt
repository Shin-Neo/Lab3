package com.example.calculator.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ConfirmDialog(message: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Xác nhận") },
        text = { Text(message) },
        confirmButton = { TextButton({ onConfirm(); onDismiss() }) { Text("Xóa") } },
        dismissButton = { TextButton(onDismiss) { Text("Hủy") } }
    )
}

@Composable
fun HistoryScreen(vm: CalculatorViewModel, onBack: () -> Unit, onDetail: (Long) -> Unit) {
    val c = LocalAppColors.current
    var deleteId by rememberSaveable { mutableStateOf<Long?>(null) }
    var clearAll by rememberSaveable { mutableStateOf(false) }

    Scaffold(
        containerColor = c.background,
        topBar = { AppHeader("Calculation History", "HistoryActivity", onBack = onBack) }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            Row(
                Modifier.fillMaxWidth().padding(vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Chạm: chi tiết · Giữ: xóa", color = c.textSecondary, fontSize = 12.sp)
                Text("${vm.history.size} records", color = c.textSecondary, fontSize = 12.sp)
            }

            if (vm.history.isEmpty()) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("Chưa có phép tính nào", color = c.textSecondary)
                }
            } else {
                LazyColumn(
                    Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(vm.history, key = { it.id }) { item ->
                        CalculationRow(item, { onDetail(item.id) }, { deleteId = item.id })
                    }
                }
            }

            SoftButton(
                text = "Clear History", bg = c.dangerBg, fg = c.danger,
                onClick = { clearAll = true },
                enabled = vm.history.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            )
        }
    }

    deleteId?.let { id ->
        ConfirmDialog("Xóa phép tính này?", { vm.delete(id) }, { deleteId = null })
    }
    if (clearAll) ConfirmDialog("Xóa toàn bộ lịch sử?", { vm.clear() }, { clearAll = false })
}