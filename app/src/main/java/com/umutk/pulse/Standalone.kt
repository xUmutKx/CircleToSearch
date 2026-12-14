package com.umutk.pulse

import android.content.Context
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat

/*
 * What Circle to Search asks of the rest of Pulse, for the standalone app: Pulse's own versions (MainActivity, PhotosGallery, ExtraTool, Sampler)
 * cut down to what this app uses. The look files themselves (PTheme, Controls, the OEM looks, the Fluent icons) are Pulse's, copied as they are.
 */

/** Pulse's settings: the standalone app has none of its own beyond Circle to Search's. */
object Cfg { fun load(@Suppress("UNUSED_PARAMETER") c: Context) {} }

/** The standalone app needs no first-start setup screen: the app's own pages ask for what they need. */
object StandaloneSetup { fun gate(@Suppress("UNUSED_PARAMETER") a: android.app.Activity): Boolean = false }

/** A store of the app's own (Pulse moves keys out of its shared file; here it is just the file). */
@Suppress("DEPRECATION")
fun ownPrefs(c: Context, name: String, @Suppress("UNUSED_PARAMETER") keep: (String) -> Boolean = { true }): android.content.SharedPreferences =
    c.getSharedPreferences(name, Context.MODE_PRIVATE or Context.MODE_MULTI_PROCESS)

/** Window background (shown before the first frame) in the colour the app is about to draw, so no wrong colour flashes at start. */
internal fun android.app.Activity.paintWindow(dark: Boolean, amoled: Boolean, themed: PTheme? = null) {
    val c = when {
        amoled && dark -> 0xFF000000.toInt()
        themed != null && !themed.material -> themed.bg.toArgb()
        dark -> 0xFF141218.toInt()
        else -> 0xFFFEF7FF.toInt()
    }
    window.setBackgroundDrawable(android.graphics.drawable.ColorDrawable(c))
    @Suppress("DEPRECATION") if (amoled && dark) window.statusBarColor = 0xFF000000.toInt()
}

/** One app in the process: its look is never handed back to anything else. */
object AppLookGuard {
    fun enter(apply: () -> Unit, paint: () -> Unit) { apply(); paint() }
    fun leave(@Suppress("UNUSED_PARAMETER") c: Context) {}
}

/** The look of a window: [lookId] (or the shared look), resolved for this composition, with Material's colours set from it. */
@Composable
fun LookHost(transparent: Boolean = false, lookId: String? = null, content: @Composable (PTheme) -> Unit) {
    val base = Themes.firstOrNull { it.id == lookId } ?: Look.theme
    val th = if (lookId == "amoled") amoledWindow() else effective(base)
    Look.resolved = if (th !== Look.theme) th else null
    val wl = when (Look.windowTheme) { "material" -> monoWindow(effective(Themes.first { it.id == "material" })); "amoled" -> amoledWindow(); else -> th }
    val acc = Look.accent
    val cs = if (th.dark) darkColorScheme(primary = acc, onPrimary = onAccent(acc), background = th.bg, surface = th.panel, onBackground = th.text, onSurface = th.text, surfaceVariant = th.panel, onSurfaceVariant = th.sub, outline = th.line)
    else lightColorScheme(primary = acc, onPrimary = onAccent(acc), background = th.bg, surface = th.panel, onBackground = th.text, onSurface = th.text, surfaceVariant = th.panel, onSurfaceVariant = th.sub, outline = th.line)
    val view = androidx.compose.ui.platform.LocalView.current
    SideEffect { WindowCompat.getInsetsController((view.context as android.app.Activity).window, view).apply { isAppearanceLightStatusBars = !th.dark; isAppearanceLightNavigationBars = !th.dark } }
    CompositionLocalProvider(LocalWindowLook provides wl) {
        MaterialTheme(colorScheme = cs) {
            if (transparent) Box(Modifier.fillMaxSize()) { content(th) }
            else Box(Modifier.fillMaxSize().background(th.wall ?: SolidColor(th.bg))) { content(th) }
        }
    }
}

/** Fades the content in again whenever [key] (the look) changes; the first composition stays still. */
@Composable
internal fun LookFade(key: Any = Look.theme.id, content: @Composable () -> Unit) {
    val a = remember { androidx.compose.animation.core.Animatable(1f) }
    var first by remember { mutableStateOf(true) }
    LaunchedEffect(key) { if (first) first = false else { a.snapTo(.25f); a.animateTo(1f, androidx.compose.animation.core.tween(220)) } }
    Box(Modifier.fillMaxSize().graphicsLayer { alpha = a.value }) { content() }
}

/** Collapsible settings section: icon + title + rotating chevron; the body expands and collapses with animation. */
@Composable
internal fun SetSection(title: String, icon: @Composable () -> Unit, startOpen: Boolean = false, content: @Composable ColumnScope.() -> Unit) {
    var open by rememberSaveable(title) { mutableStateOf(startOpen) }
    val rot by animateFloatAsState(if (open) 90f else 0f, androidx.compose.animation.core.tween(200), label = "chev")
    Column(Modifier.fillMaxWidth()) {
        Row(Modifier.fillMaxWidth().clickable { open = !open }.padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            key(T.id) { icon() }
            Text(title, Modifier.weight(1f).padding(start = 14.dp), color = T.text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Icon(androidx.compose.material.icons.Icons.AutoMirrored.Filled.KeyboardArrowRight, null, Modifier.size(22.dp).graphicsLayer { rotationZ = rot }, T.sub)
        }
        androidx.compose.animation.AnimatedVisibility(open) {
            Column(Modifier.fillMaxWidth().padding(start = 4.dp, top = 4.dp, bottom = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp), content = content)
        }
    }
}

/** Full-width settings row: icon, title, current value as secondary text; [trailing] for a control. */
@Composable
internal fun SetRow(icon: @Composable () -> Unit, title: String, value: String? = null, onClick: (() -> Unit)? = null, trailing: (@Composable () -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier).heightIn(min = 48.dp).padding(vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
        key(T.id) { icon() }
        Column(Modifier.weight(1f).padding(start = 14.dp)) {
            Text(title, color = T.text, fontSize = 16.sp)
            if (!value.isNullOrEmpty()) Text(value, color = T.sub, fontSize = 13.sp)
        }
        if (trailing != null) key(T.id) { trailing() }
    }
}

/** Small look preview used inside the look dialog: the look's own background, panel, bar and accent. */
@Composable
internal fun LookThumb(th: PTheme) {
    val sh = RoundedCornerShape(if (th.material) 8.dp else 2.dp)
    Box(Modifier.size(34.dp, 48.dp).clip(sh).background(th.bg).border(1.dp, th.line, sh)) {
        Box(Modifier.fillMaxWidth().height(9.dp).then(th.title?.let { Modifier.background(it) } ?: Modifier.background(th.panel)))
        Box(Modifier.align(Alignment.Center).size(14.dp).background(th.accent.copy(alpha = 1f), if (th.material) CircleShape else androidx.compose.ui.graphics.RectangleShape))
        Box(Modifier.align(Alignment.BottomCenter).padding(bottom = 4.dp).size(24.dp, 6.dp).background(th.panel))
    }
}

/** Root commands (su): the screenshot settings, the navigation bar's hold and the accessibility switch use it when the phone is rooted. */
object Shell {
    @Volatile var root: Boolean? = null

    private fun exec(vararg cmd: String): String = runCatching {
        val p = ProcessBuilder(*cmd).redirectErrorStream(true).start()
        val out = p.inputStream.bufferedReader().readText()
        p.waitFor(); out
    }.getOrDefault("")

    fun runRoot(cmd: String): String = exec("su", "-c", cmd)

    fun detectRoot(): Boolean {
        val ok = runRoot("id").contains("uid=0")
        root = ok
        return ok
    }
}
