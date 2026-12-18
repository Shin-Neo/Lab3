package com.example.calculator.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.model.*
import java.text.SimpleDateFormat
import java.util.*

// ===== Bảng màu =====
data class AppColors(
    val dark: Boolean,
    val header: Color,
    val onHeader: Color,
    val background: Color,
    val card: Color,
    val accent: Color,
    val accentSoft: Color,
    val onAccentSoft: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val divider: Color,
    val dangerBg: Color,
    val danger: Color,
    val inputBorder: Color
)

val LightPalette = AppColors(
    dark = false,
    header = Color(0xFF2447A6),
    onHeader = Color.White,
    background = Color(0xFFF4F6FC),
    card = Color.White,
    accent = Color(0xFF2447A6),
    accentSoft = Color(0xFFDCE6FB),
    onAccentSoft = Color(0xFF2447A6),
    textPrimary = Color(0xFF1B1F2A),
    textSecondary = Color(0xFF6B7280),
    divider = Color(0xFFE5E7EB),
    dangerBg = Color(0xFFFFE1E1),
    danger = Color(0xFFC62828),
    inputBorder = Color(0xFFD0D5DD)
)

val DarkPalette = AppColors(
    dark = true,
    header = Color(0xFF1A2C66),
    onHeader = Color.White,
    background = Color(0xFF111522),
    card = Color(0xFF1C2233),
    accent = Color(0xFF4F7BEA),
    accentSoft = Color(0xFF26335C),
    onAccentSoft = Color(0xFFBFD0FF),
    textPrimary = Color(0xFFF1F3F9),
    textSecondary = Color(0xFF9AA3B5),
    divider = Color(0xFF2B3347),
    dangerBg = Color(0xFF4A2327),
    danger = Color(0xFFFF8A80),
    inputBorder = Color(0xFF3A4259)
)

val LocalAppColors = staticCompositionLocalOf { LightPalette }

data class OpStyle(val bg: Color, val fg: Color)

// Mỗi phép tính có một màu riêng cho ô biểu tượng và kết quả
fun Operation.style(dark: Boolean): OpStyle {
    val base = when (this) {
        Operation.ADD -> Color(0xFF1E8E3E)
        Operation.SUB -> Color(0xFF2F6BE0)
        Operation.MUL -> Color(0xFF7A3FE0)
        Operation.DIV -> Color(0xFFD9531E)
        Operation.MOD -> Color(0xFF0E8A8A)
        Operation.POW -> Color(0xFFC2185B)
    }
    return if (dark) OpStyle(base.copy(alpha = 0.25f), lerp(base, Color.White, 0.45f))
    else OpStyle(base.copy(alpha = 0.12f), base)
}

// ===== Thành phần dùng chung =====
@Composable
fun AppHeader(
    title: String,
    subtitle: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    val c = LocalAppColors.current
    Row(
        Modifier
            .fillMaxWidth()
            .background(c.header)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            Text(
                "←", color = c.onHeader, fontSize = 22.sp,
                modifier = Modifier
                    .clickable { onBack() }
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
            Spacer(Modifier.width(4.dp))
        }
        Column(Modifier.weight(1f)) {
            Text(title, color = c.onHeader, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = c.onHeader.copy(alpha = 0.75f), fontSize = 12.sp)
        }
        actions()
    }
}

@Composable
fun SoftButton(
    text: String,
    bg: Color,
    fg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = bg,
            contentColor = fg,
            disabledContainerColor = bg.copy(alpha = 0.5f),
            disabledContentColor = fg.copy(alpha = 0.5f)
        )
    ) { Text(text, fontWeight = FontWeight.Bold) }
}

@Composable
fun InfoRow(label: String, value: String) {
    val c = LocalAppColors.current
    Column {
        Row(
            Modifier.fillMaxWidth().padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, color = c.textSecondary, fontSize = 14.sp)
            Text(value, color = c.textPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
        HorizontalDivider(color = c.divider)
    }
}

// ===== Dòng lịch sử =====
fun formatTime(t: Long): String =
    SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date(t))

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CalculationRow(item: Calculation, onClick: () -> Unit, onLongClick: () -> Unit) {
    val c = LocalAppColors.current
    val s = item.operation.style(c.dark)
    val shape = RoundedCornerShape(12.dp)

    Row(
        Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(c.card)
            .combinedClickable(onClick = onClick, onLongClick = onLongClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(s.bg),
            contentAlignment = Alignment.Center
        ) {
            Text(item.operation.symbol, color = s.fg, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(item.expression, color = c.textPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(formatTime(item.timestamp), color = c.textSecondary, fontSize = 12.sp)
        }
        Text(item.result.pretty(), color = s.fg, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    }
}