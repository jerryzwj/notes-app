package eu.wenjun.notes

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.ColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * 外观：默认浅色（米白底 + 白卡片 + 翠绿强调），可切深色（深墨绿石墨底 + 亮翠绿强调）。
 * 两套共用一套语义色名，切换时只换值，所有界面自动跟着变。
 */
object Look {
    var dark by mutableStateOf(false)
}

private val LightBg = Color(0xFFE8F1EC)
private val LightBgTop = Color(0xFFF2F9F5)
private val LightPanel = Color(0xFFFFFFFF)
private val LightPanel2 = Color(0xFFEDF4F0)
private val LightInk = Color(0xFF0B1A14)
private val LightInk2 = Color(0xFF4A5851)
private val LightMuted = Color(0xFF82908A)
private val LightLine = Color(0xFFDCE7E1)
private val LightAccent = Color(0xFF0E9E74)
private val LightDanger = Color(0xFFD2473F)

private val DarkBg = Color(0xFF070D0B)
private val DarkBgTop = Color(0xFF0D1A15)
private val DarkPanel = Color(0xFF141E1A)
private val DarkPanel2 = Color(0xFF1E2A25)
private val DarkInk = Color(0xFFEEF7F2)
private val DarkInk2 = Color(0xFFB0C1BA)
private val DarkMuted = Color(0xFF77887F)
private val DarkLine = Color(0xFF25322C)
private val DarkAccent = Color(0xFF3DDCAA)
private val DarkDanger = Color(0xFFF08C82)

val Bg: Color get() = if (Look.dark) DarkBg else LightBg
val BgTop: Color get() = if (Look.dark) DarkBgTop else LightBgTop
val Panel: Color get() = if (Look.dark) DarkPanel else LightPanel
val Panel2: Color get() = if (Look.dark) DarkPanel2 else LightPanel2
val Ink: Color get() = if (Look.dark) DarkInk else LightInk
val Ink2: Color get() = if (Look.dark) DarkInk2 else LightInk2
val Muted: Color get() = if (Look.dark) DarkMuted else LightMuted
val Line: Color get() = if (Look.dark) DarkLine else LightLine
val Accent: Color get() = if (Look.dark) DarkAccent else LightAccent
val Danger: Color get() = if (Look.dark) DarkDanger else LightDanger

/** 压在强调色上的文字：浅色主题用白字，深色主题用深墨绿字。 */
val AccentInk: Color get() = if (Look.dark) Color(0xFF06211A) else Color(0xFFFFFFFF)

/** 强调色的浅底：选中态胶囊、聚焦环用。 */
val AccentSoft: Color get() = if (Look.dark) Color(0x2E3DDCAA) else Color(0x1F0E9E74)

/** 分段切换的凹槽与滑块：深色下凹槽更暗、滑块更亮，浅色反过来。 */
val TrackBg: Color get() = if (Look.dark) Color(0xFF121C18) else Color(0xFFE4EEE9)
val ThumbBg: Color get() = if (Look.dark) Color(0xFF2A3B34) else Color(0xFFFFFFFF)

/** 整屏背景：自上而下的极淡渐变，模拟流体云的光感，避免大块死平色。 */
val BgBrush: Brush get() = Brush.verticalGradient(listOf(BgTop, Bg))

/** 卡片、胶囊统一圆角，和网页端的 22px 对齐。 */
val CardShape = RoundedCornerShape(22.dp)
val CardShapeSm = RoundedCornerShape(18.dp)
val PillShape = RoundedCornerShape(50)

@Composable
private fun notesColorScheme(): ColorScheme =
    if (Look.dark) {
        darkColorScheme(
            primary = Accent,
            onPrimary = AccentInk,
            background = Bg,
            onBackground = Ink,
            surface = Panel,
            onSurface = Ink,
            surfaceVariant = Panel2,
            onSurfaceVariant = Ink2,
            outline = Line,
            error = Danger,
            // M3 的菜单/弹层容器色来自 surfaceContainer 系列，这里显式给值，
            // 免得深色模式下菜单还是浅色皮肤（白底白字像白屏）
            surfaceContainerLowest = Panel,
            surfaceContainerLow = Panel,
            surfaceContainer = Panel2,
            surfaceContainerHigh = Panel2,
            surfaceContainerHighest = Panel2
        )
    } else {
        lightColorScheme(
            primary = Accent,
            onPrimary = AccentInk,
            background = Bg,
            onBackground = Ink,
            surface = Panel,
            onSurface = Ink,
            surfaceVariant = Panel2,
            onSurfaceVariant = Ink2,
            outline = Line,
            error = Danger,
            surfaceContainerLowest = Panel,
            surfaceContainerLow = Panel,
            surfaceContainer = Panel2,
            surfaceContainerHigh = Panel2,
            surfaceContainerHighest = Panel2
        )
    }

/**
 * 菜单/弹层专用：Popup 是独立的一次性合成，MaterialTheme 变化有时传不进去，
 * 这里在弹层自己的作用域里重新给一遍当前配色，保证深色模式下不会出现白底白字。
 */
@Composable
fun NotesMenuTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = notesColorScheme(), typography = Typography(), content = content)
}

/** 统一外观的下拉菜单：容器色跟着当前主题走，深色模式不会白底白字。 */
@Composable
fun NotesDropdownMenu(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit
) {
    NotesMenuTheme {
        androidx.compose.material3.DropdownMenu(
            expanded = expanded,
            onDismissRequest = onDismissRequest,
            content = content
        )
    }
}

@Composable
fun NotesTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = notesColorScheme(), typography = Typography(), content = content)
}
