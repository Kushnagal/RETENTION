package com.retention.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// ─── Palette ────────────────────────────────────────────────────────────────
val Black       = Color(0xFF0A0A0A)
val Surface900  = Color(0xFF111111)
val Surface800  = Color(0xFF1A1A1A)
val Surface700  = Color(0xFF242424)
val Surface600  = Color(0xFF2E2E2E)
val Surface500  = Color(0xFF3A3A3A)

val White       = Color(0xFFFFFFFF)
val White90     = Color(0xE6FFFFFF)
val White70     = Color(0xB3FFFFFF)
val White40     = Color(0x66FFFFFF)
val White15     = Color(0x26FFFFFF)
val White08     = Color(0x14FFFFFF)

val Accent      = Color(0xFFE8E8E8)   // near-white accent
val AccentDim   = Color(0xFF9E9E9E)
val AccentSub   = Color(0xFF5C5C5C)

val Green       = Color(0xFF4CAF7D)
val GreenDim    = Color(0xFF2A5C44)
val Blue        = Color(0xFF5B9CF6)
val BlueDim     = Color(0xFF1E3A6E)
val Amber       = Color(0xFFFFB74D)
val AmberDim    = Color(0xFF5C3F00)
val Red         = Color(0xFFEF5350)

// ─── ColorScheme ─────────────────────────────────────────────────────────────
private val DarkColorScheme = darkColorScheme(
    primary          = White,
    onPrimary        = Black,
    primaryContainer = Surface700,
    onPrimaryContainer = White90,
    secondary        = AccentDim,
    onSecondary      = White,
    secondaryContainer = Surface600,
    onSecondaryContainer = White70,
    tertiary         = Blue,
    onTertiary       = White,
    background       = Black,
    onBackground     = White,
    surface          = Surface800,
    onSurface        = White,
    surfaceVariant   = Surface700,
    onSurfaceVariant = White70,
    outline          = Surface500,
    outlineVariant   = Surface600,
    error            = Red,
    onError          = White,
    inverseSurface   = White,
    inverseOnSurface = Black,
)

@Composable
fun RetentionTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography  = RetentionTypography,
        content     = content,
    )
}
package com.retention.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Using system sans – in a real project swap for a custom font loaded via res/font
val RetentionTypography = Typography(
    displayLarge = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W300,
        fontSize    = 56.sp,
        lineHeight  = 62.sp,
        letterSpacing = (-1).sp,
    ),
    displayMedium = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W300,
        fontSize    = 44.sp,
        lineHeight  = 50.sp,
        letterSpacing = (-0.5).sp,
    ),
    displaySmall = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W400,
        fontSize    = 36.sp,
        lineHeight  = 42.sp,
        letterSpacing = 0.sp,
    ),
    headlineLarge = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W600,
        fontSize    = 28.sp,
        lineHeight  = 34.sp,
        letterSpacing = (-0.5).sp,
    ),
    headlineMedium = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W600,
        fontSize    = 22.sp,
        lineHeight  = 28.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineSmall = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W600,
        fontSize    = 18.sp,
        lineHeight  = 24.sp,
        letterSpacing = 0.sp,
    ),
    titleLarge = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W500,
        fontSize    = 16.sp,
        lineHeight  = 22.sp,
        letterSpacing = 0.sp,
    ),
    titleMedium = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W500,
        fontSize    = 14.sp,
        lineHeight  = 20.sp,
        letterSpacing = 0.1.sp,
    ),
    titleSmall = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W500,
        fontSize    = 12.sp,
        lineHeight  = 16.sp,
        letterSpacing = 0.1.sp,
    ),
    bodyLarge = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W400,
        fontSize    = 15.sp,
        lineHeight  = 22.sp,
        letterSpacing = 0.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W400,
        fontSize    = 13.sp,
        lineHeight  = 19.sp,
        letterSpacing = 0.sp,
    ),
    bodySmall = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W400,
        fontSize    = 11.sp,
        lineHeight  = 16.sp,
        letterSpacing = 0.4.sp,
    ),
    labelLarge = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W600,
        fontSize    = 13.sp,
        lineHeight  = 18.sp,
        letterSpacing = 0.5.sp,
    ),
    labelMedium = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W500,
        fontSize    = 11.sp,
        lineHeight  = 14.sp,
        letterSpacing = 0.5.sp,
    ),
    labelSmall = TextStyle(
        fontFamily  = FontFamily.Default,
        fontWeight  = FontWeight.W500,
        fontSize    = 10.sp,
        lineHeight  = 14.sp,
        letterSpacing = 0.5.sp,
    ),
)
package com.retention.app.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.theme.*

// ─── Primary Button ──────────────────────────────────────────────────────────
@Composable
fun RetentionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor    = White,
            contentColor      = Black,
            disabledContainerColor = Surface600,
            disabledContentColor   = AccentSub,
        ),
        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp),
    ) {
        Text(
            text       = text,
            style      = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.W700,
            letterSpacing = 0.8.sp,
        )
    }
}

// ─── Ghost / Outlined Button ─────────────────────────────────────────────────
@Composable
fun RetentionOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedButtonDefaults.outlinedButtonColors(
            contentColor = White70,
        ),
        border = ButtonDefaults.outlinedButtonBorder.copy(
            width = 1.dp,
        ),
    ) {
        Text(
            text  = text,
            style = MaterialTheme.typography.labelLarge,
        )
    }
}

// ─── Icon Action Button (round) ──────────────────────────────────────────────
@Composable
fun RoundIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = White,
    containerColor: Color = Surface700,
    size: Dp = 48.dp,
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(containerColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(bounded = true),
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector        = icon,
            contentDescription = contentDescription,
            tint               = tint,
            modifier           = Modifier.size(size * 0.42f),
        )
    }
}

// ─── Section Header ──────────────────────────────────────────────────────────
@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    trailingText: String? = null,
    onTrailingClick: (() -> Unit)? = null,
) {
    Row(
        modifier            = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment   = Alignment.CenterVertically,
    ) {
        Text(
            text  = title,
            style = MaterialTheme.typography.titleMedium,
            color = AccentDim,
        )
        if (trailingText != null) {
            Text(
                text     = trailingText,
                style    = MaterialTheme.typography.labelMedium,
                color    = AccentSub,
                modifier = Modifier.clickable(enabled = onTrailingClick != null) {
                    onTrailingClick?.invoke()
                },
            )
        }
    }
}

// ─── Chip ─────────────────────────────────────────────────────────────────────
@Composable
fun RetentionChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg = if (selected) White else Surface700
    val fg = if (selected) Black else White70

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text  = label,
            style = MaterialTheme.typography.labelMedium,
            color = fg,
        )
    }
}

// ─── Divider ─────────────────────────────────────────────────────────────────
@Composable
fun SubtleDivider(modifier: Modifier = Modifier) {
    Divider(
        modifier  = modifier,
        thickness = 0.5.dp,
        color     = White08,
    )
}

// ─── Stat Card ───────────────────────────────────────────────────────────────
@Composable
fun StatCard(
    label: String,
    value: String,
    unit: String = "",
    accentColor: Color = White,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        Text(
            text  = label,
            style = MaterialTheme.typography.bodySmall,
            color = AccentSub,
        )
        Spacer(Modifier.height(6.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(
                text  = value,
                style = MaterialTheme.typography.headlineLarge,
                color = accentColor,
            )
            if (unit.isNotEmpty()) {
                Spacer(Modifier.width(4.dp))
                Text(
                    text     = unit,
                    style    = MaterialTheme.typography.bodySmall,
                    color    = AccentSub,
                    modifier = Modifier.padding(bottom = 4.dp),
                )
            }
        }
    }
}

// ─── Animated Progress Bar ───────────────────────────────────────────────────
@Composable
fun RetentionProgressBar(
    progress: Float,          // 0f..1f
    modifier: Modifier = Modifier,
    color: Color = White,
    trackColor: Color = Surface600,
    height: Dp = 4.dp,
) {
    val animatedProgress by animateFloatAsState(
        targetValue    = progress,
        animationSpec  = tween(800, easing = FastOutSlowInEasing),
        label          = "progress",
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(CircleShape)
            .background(trackColor),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(color),
        )
    }
}

// ─── Glow dot indicator ───────────────────────────────────────────────────────
@Composable
fun GlowDot(
    color: Color = Green,
    size: Dp = 8.dp,
    modifier: Modifier = Modifier,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "glow")
    val alpha by infiniteTransition.animateFloat(
        initialValue   = 0.3f,
        targetValue    = 1f,
        animationSpec  = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "glowAlpha",
    )
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(color.copy(alpha = alpha)),
    )
}

// ─── Badge ────────────────────────────────────────────────────────────────────
@Composable
fun RetentionBadge(
    text: String,
    color: Color = White15,
    textColor: Color = White70,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color)
            .padding(horizontal = 8.dp, vertical = 3.dp),
    ) {
        Text(
            text  = text,
            style = MaterialTheme.typography.labelSmall,
            color = textColor,
        )
    }
}
package com.retention.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.components.*
import com.retention.app.ui.theme.*

// ─── Auth Screen ─────────────────────────────────────────────────────────────
@Composable
fun AuthScreen(
    onLoginSuccess: () -> Unit = {},
    onSignupSuccess: () -> Unit = {},
) {
    var isLogin by remember { mutableStateOf(true) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Entrance animation
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Black),
    ) {
        // Subtle radial gradient backdrop
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors  = listOf(Surface800, Black),
                        radius  = 900f,
                        center  = androidx.compose.ui.geometry.Offset(0.5f, 0.1f),
                    )
                ),
        )

        AnimatedVisibility(
            visible = visible,
            enter   = fadeIn(tween(600)) + slideInVertically(tween(600)) { it / 6 },
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(Modifier.height(80.dp))

                // ── Logo ──
                LogoMark()

                Spacer(Modifier.height(8.dp))

                Text(
                    text  = "Study smarter, retain more.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = AccentSub,
                )

                Spacer(Modifier.height(52.dp))

                // ── Tab Switcher ──
                AuthTabRow(
                    isLogin   = isLogin,
                    onSelect  = { isLogin = it },
                )

                Spacer(Modifier.height(32.dp))

                // ── Form ──
                AnimatedContent(
                    targetState = isLogin,
                    transitionSpec = {
                        fadeIn(tween(250)) togetherWith fadeOut(tween(200))
                    },
                    label = "authForm",
                ) { login ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        if (!login) {
                            RetentionTextField(
                                value         = name,
                                onValueChange = { name = it },
                                label         = "Full Name",
                                placeholder   = "Rohit Kumar",
                                leadingIcon   = Icons.Outlined.Person,
                            )
                        }
                        RetentionTextField(
                            value         = email,
                            onValueChange = { email = it },
                            label         = "Email",
                            placeholder   = "rohit@example.com",
                            leadingIcon   = Icons.Outlined.Email,
                            keyboardType  = KeyboardType.Email,
                        )
                        RetentionTextField(
                            value         = password,
                            onValueChange = { password = it },
                            label         = "Password",
                            placeholder   = "••••••••",
                            leadingIcon   = Icons.Outlined.Lock,
                            isPassword    = true,
                            passwordVisible = passwordVisible,
                            onTogglePassword = { passwordVisible = !passwordVisible },
                        )
                    }
                }

                if (isLogin) {
                    Spacer(Modifier.height(10.dp))
                    Text(
                        text     = "Forgot password?",
                        style    = MaterialTheme.typography.bodySmall,
                        color    = AccentSub,
                        modifier = Modifier
                            .align(Alignment.End)
                            .clickable { },
                    )
                }

                Spacer(Modifier.height(28.dp))

                RetentionButton(
                    text      = if (isLogin) "SIGN IN" else "CREATE ACCOUNT",
                    onClick   = if (isLogin) onLoginSuccess else onSignupSuccess,
                    modifier  = Modifier.fillMaxWidth(),
                )

                Spacer(Modifier.height(20.dp))

                OrDivider()

                Spacer(Modifier.height(20.dp))

                // ── Google SSO stub ──
                GoogleButton()

                Spacer(Modifier.height(40.dp))

                // ── Switch auth mode ──
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment     = Alignment.CenterVertically,
                ) {
                    Text(
                        text  = if (isLogin) "Don't have an account? " else "Already have an account? ",
                        style = MaterialTheme.typography.bodySmall,
                        color = AccentSub,
                    )
                    Text(
                        text     = if (isLogin) "Sign up" else "Sign in",
                        style    = MaterialTheme.typography.bodySmall,
                        color    = White,
                        fontWeight = FontWeight.W600,
                        modifier = Modifier.clickable { isLogin = !isLogin },
                    )
                }
            }
        }
    }
}

// ─── Logo ─────────────────────────────────────────────────────────────────────
@Composable
fun LogoMark(modifier: Modifier = Modifier) {
    Column(
        modifier            = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Geometric mark: nested squares rotated
        Box(
            modifier = Modifier.size(52.dp),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .border(1.5.dp, White40, RoundedCornerShape(14.dp))
                    .background(Surface800),
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(White),
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text       = "RETENTION",
            style      = MaterialTheme.typography.headlineMedium,
            color      = White,
            letterSpacing = 4.sp,
            fontWeight = FontWeight.W700,
        )
    }
}

// ─── Tab Row ──────────────────────────────────────────────────────────────────
@Composable
fun AuthTabRow(
    isLogin: Boolean,
    onSelect: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface800)
            .padding(4.dp),
    ) {
        listOf(true to "Sign In", false to "Sign Up").forEach { (value, label) ->
            val selected = isLogin == value
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (selected) White else Color.Transparent)
                    .clickable { onSelect(value) }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text  = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) Black else AccentSub,
                )
            }
        }
    }
}

// ─── Text Field ───────────────────────────────────────────────────────────────
@Composable
fun RetentionTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    leadingIcon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    passwordVisible: Boolean = false,
    onTogglePassword: () -> Unit = {},
) {
    val visualTrans = if (isPassword && !passwordVisible)
        PasswordVisualTransformation() else VisualTransformation.None

    OutlinedTextField(
        value         = value,
        onValueChange = onValueChange,
        modifier      = Modifier.fillMaxWidth(),
        label         = { Text(label, style = MaterialTheme.typography.bodySmall) },
        placeholder   = { Text(placeholder, color = AccentSub, style = MaterialTheme.typography.bodyMedium) },
        leadingIcon   = if (leadingIcon != null) {
            { Icon(leadingIcon, null, tint = AccentSub, modifier = Modifier.size(18.dp)) }
        } else null,
        trailingIcon  = if (isPassword) {
            {
                IconButton(onClick = onTogglePassword) {
                    Icon(
                        imageVector        = if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                        contentDescription = "Toggle password",
                        tint               = AccentSub,
                        modifier           = Modifier.size(18.dp),
                    )
                }
            }
        } else null,
        keyboardOptions        = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation   = visualTrans,
        singleLine             = true,
        shape                  = RoundedCornerShape(14.dp),
        colors                 = OutlinedTextFieldDefaults.colors(
            focusedBorderColor       = White40,
            unfocusedBorderColor     = Surface600,
            focusedContainerColor    = Surface800,
            unfocusedContainerColor  = Surface800,
            focusedTextColor         = White,
            unfocusedTextColor       = White70,
            cursorColor              = White,
            focusedLabelColor        = White70,
            unfocusedLabelColor      = AccentSub,
        ),
    )
}

// ─── OR Divider ───────────────────────────────────────────────────────────────
@Composable
fun OrDivider() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Divider(modifier = Modifier.weight(1f), color = White08, thickness = 0.5.dp)
        Text(
            text     = "  or  ",
            style    = MaterialTheme.typography.labelSmall,
            color    = AccentSub,
        )
        Divider(modifier = Modifier.weight(1f), color = White08, thickness = 0.5.dp)
    }
}

// ─── Google Button ────────────────────────────────────────────────────────────
@Composable
fun GoogleButton() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(14.dp))
            .border(0.5.dp, Surface600, RoundedCornerShape(14.dp))
            .background(Surface800)
            .clickable { },
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            // G logo placeholder (in real app, use painterResource)
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(White15),
            ) {
                Text(
                    text      = "G",
                    color     = White,
                    fontSize  = 11.sp,
                    fontWeight = FontWeight.W700,
                    modifier  = Modifier.align(Alignment.Center),
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text  = "Continue with Google",
                style = MaterialTheme.typography.labelLarge,
                color = White70,
            )
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "Auth – Sign In",
)
@Composable
fun AuthScreenPreview() {
    com.retention.app.ui.theme.RetentionTheme {
        AuthScreen()
    }
}
package com.retention.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.components.*
import com.retention.app.ui.theme.*

// ─── Dummy Data ───────────────────────────────────────────────────────────────
data class UploadItem(
    val id: Int,
    val title: String,
    val subject: String,
    val pagesCount: Int,
    val timeAgo: String,
    val progress: Float,
    val accentColor: Color,
)

val dummyUploads = listOf(
    UploadItem(1, "Chapter 4: Photosynthesis", "Biology", 12, "2h ago", 0.85f, Green),
    UploadItem(2, "Newton's Laws of Motion", "Physics", 8, "Yesterday", 0.60f, Blue),
    UploadItem(3, "Mughal Empire Overview", "History", 15, "2 days ago", 0.40f, Amber),
    UploadItem(4, "Integration & Derivatives", "Mathematics", 10, "3 days ago", 0.92f, Color(0xFFB388FF)),
    UploadItem(5, "Cell Division – Mitosis", "Biology", 6, "4 days ago", 0.30f, Green),
)

val dummySubjects = listOf("All", "Biology", "Physics", "History", "Mathematics", "Chemistry")

// ─── Home Screen ──────────────────────────────────────────────────────────────
@Composable
fun HomeScreen(
    onCaptureClick: () -> Unit = {},
    onUploadClick: () -> Unit = {},
    onItemClick: (UploadItem) -> Unit = {},
    onProgressClick: () -> Unit = {},
    onQuizClick: () -> Unit = {},
) {
    var selectedSubject by remember { mutableStateOf("All") }

    Scaffold(
        modifier           = Modifier.background(Black),
        containerColor     = Black,
        floatingActionButton = {
            RetentionFAB(onClick = onCaptureClick)
        },
        floatingActionButtonPosition = FabPosition.End,
    ) { innerPadding ->
        LazyColumn(
            modifier            = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding      = PaddingValues(bottom = 90.dp),
        ) {
            // ── Top Bar ──
            item {
                HomeTopBar(
                    onProgressClick = onProgressClick,
                    onQuizClick     = onQuizClick,
                )
            }

            // ── Greeting & Streak ──
            item {
                Spacer(Modifier.height(24.dp))
                GreetingSection()
                Spacer(Modifier.height(28.dp))
            }

            // ── Quick Actions ──
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    SectionHeader(title = "QUICK ACTIONS")
                    Spacer(Modifier.height(14.dp))
                    QuickActionsRow(
                        onCaptureClick = onCaptureClick,
                        onUploadClick  = onUploadClick,
                    )
                }
                Spacer(Modifier.height(32.dp))
            }

            // ── Subject Filter ──
            item {
                Column {
                    SectionHeader(
                        title        = "RECENT UPLOADS",
                        trailingText = "See all",
                        modifier     = Modifier.padding(horizontal = 20.dp),
                    )
                    Spacer(Modifier.height(14.dp))
                    SubjectFilterRow(
                        subjects         = dummySubjects,
                        selectedSubject  = selectedSubject,
                        onSubjectSelect  = { selectedSubject = it },
                    )
                    Spacer(Modifier.height(16.dp))
                }
            }

            // ── Upload Cards ──
            val filtered = if (selectedSubject == "All") dummyUploads
            else dummyUploads.filter { it.subject == selectedSubject }

            items(filtered) { item ->
                UploadCard(
                    item     = item,
                    onClick  = { onItemClick(item) },
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

// ─── Top Bar ──────────────────────────────────────────────────────────────────
@Composable
fun HomeTopBar(
    onProgressClick: () -> Unit,
    onQuizClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text       = "RETENTION",
            style      = MaterialTheme.typography.titleLarge,
            color      = White,
            letterSpacing = 3.sp,
            fontWeight = FontWeight.W700,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            RoundIconButton(
                icon               = Icons.Outlined.QueryStats,
                contentDescription = "Progress",
                onClick            = onProgressClick,
                size               = 40.dp,
            )
            RoundIconButton(
                icon               = Icons.Outlined.Notifications,
                contentDescription = "Quiz timer",
                onClick            = onQuizClick,
                size               = 40.dp,
            )
        }
    }
}

// ─── Greeting ────────────────────────────────────────────────────────────────
@Composable
fun GreetingSection() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        Text(
            text  = "Good morning,",
            style = MaterialTheme.typography.bodyMedium,
            color = AccentSub,
        )
        Spacer(Modifier.height(2.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text  = "Rohit 👋",
                style = MaterialTheme.typography.headlineLarge,
                color = White,
            )
        }
        Spacer(Modifier.height(14.dp))
        // Streak banner
        StreakBanner()
    }
}

@Composable
fun StreakBanner() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.horizontalGradient(listOf(Surface800, Surface700))
            )
            .border(0.5.dp, White08, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "🔥", fontSize = 20.sp)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text  = "7-day streak",
                    style = MaterialTheme.typography.titleSmall,
                    color = White,
                )
                Text(
                    text  = "Keep it up! Quiz in 2h",
                    style = MaterialTheme.typography.bodySmall,
                    color = AccentSub,
                )
            }
        }
        RetentionBadge(
            text      = "ACTIVE",
            color     = GreenDim,
            textColor = Green,
        )
    }
}

// ─── Quick Actions ────────────────────────────────────────────────────────────
@Composable
fun QuickActionsRow(
    onCaptureClick: () -> Unit,
    onUploadClick: () -> Unit,
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        QuickActionCard(
            icon    = Icons.Outlined.PhotoCamera,
            title   = "Capture",
            subtitle = "Take a photo",
            onClick = onCaptureClick,
            modifier = Modifier.weight(1f),
        )
        QuickActionCard(
            icon    = Icons.Outlined.Upload,
            title   = "Upload",
            subtitle = "From gallery",
            onClick = onUploadClick,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
fun QuickActionCard(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // pulse animation on icon
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val scale by infiniteTransition.animateFloat(
        initialValue  = 0.95f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(
            animation  = tween(1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scale",
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(18.dp),
    ) {
        Column {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(White15),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector        = icon,
                    contentDescription = title,
                    tint               = White,
                    modifier           = Modifier.size(22.dp),
                )
            }
            Spacer(Modifier.height(14.dp))
            Text(
                text  = title,
                style = MaterialTheme.typography.titleMedium,
                color = White,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text  = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = AccentSub,
            )
        }
    }
}

// ─── Subject Filter ───────────────────────────────────────────────────────────
@Composable
fun SubjectFilterRow(
    subjects: List<String>,
    selectedSubject: String,
    onSubjectSelect: (String) -> Unit,
) {
    LazyRow(
        contentPadding        = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(subjects) { subject ->
            RetentionChip(
                label    = subject,
                selected = subject == selectedSubject,
                onClick  = { onSubjectSelect(subject) },
            )
        }
    }
}

// ─── Upload Card ──────────────────────────────────────────────────────────────
@Composable
fun UploadCard(
    item: UploadItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Color accent bar + subject initial
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(item.accentColor.copy(alpha = 0.12f))
                .border(0.5.dp, item.accentColor.copy(alpha = 0.3f), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text  = item.subject.first().toString(),
                style = MaterialTheme.typography.headlineSmall,
                color = item.accentColor,
            )
        }

        Spacer(Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text     = item.title,
                style    = MaterialTheme.typography.titleMedium,
                color    = White,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.height(2.dp))
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment     = Alignment.CenterVertically,
            ) {
                Text(
                    text  = item.subject,
                    style = MaterialTheme.typography.bodySmall,
                    color = item.accentColor.copy(alpha = 0.8f),
                )
                Text("·", color = AccentSub, style = MaterialTheme.typography.bodySmall)
                Text(
                    text  = "${item.pagesCount} pages",
                    style = MaterialTheme.typography.bodySmall,
                    color = AccentSub,
                )
            }
            Spacer(Modifier.height(10.dp))
            RetentionProgressBar(
                progress  = item.progress,
                color     = item.accentColor,
                height    = 3.dp,
            )
        }

        Spacer(Modifier.width(12.dp))

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text  = item.timeAgo,
                style = MaterialTheme.typography.labelSmall,
                color = AccentSub,
            )
            Spacer(Modifier.height(8.dp))
            Icon(
                imageVector        = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint               = AccentSub,
                modifier           = Modifier.size(18.dp),
            )
        }
    }
}

// ─── FAB ──────────────────────────────────────────────────────────────────────
@Composable
fun RetentionFAB(onClick: () -> Unit) {
    FloatingActionButton(
        onClick           = onClick,
        containerColor    = White,
        contentColor      = Black,
        shape             = RoundedCornerShape(16.dp),
        modifier          = Modifier.size(58.dp),
    ) {
        Icon(
            imageVector        = Icons.Default.Add,
            contentDescription = "Capture",
            modifier           = Modifier.size(26.dp),
        )
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "Home Screen",
)
@Composable
fun HomeScreenPreview() {
    com.retention.app.ui.theme.RetentionTheme {
        HomeScreen()
    }
}
package com.retention.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.components.*
import com.retention.app.ui.theme.*

// ─── Dummy Content ────────────────────────────────────────────────────────────
data class NotePoint(val emoji: String, val text: String)
data class ChatMessage(val text: String, val isUser: Boolean, val time: String)

val dummyNotePoints = listOf(
    NotePoint("🌱", "Photosynthesis converts light energy into chemical energy stored in glucose."),
    NotePoint("☀️", "Two stages: Light-dependent reactions (in thylakoid) and Calvin Cycle (in stroma)."),
    NotePoint("💧", "Water molecules are split during the light stage, releasing O₂ as a byproduct."),
    NotePoint("🔬", "Chlorophyll absorbs red and blue light most effectively; reflects green."),
    NotePoint("⚡", "ATP and NADPH are produced in light reactions, fueling the Calvin Cycle."),
    NotePoint("🌿", "6CO₂ + 6H₂O + light → C₆H₁₂O₆ + 6O₂ is the overall equation."),
)

val dummySummary = "Photosynthesis is the fundamental process by which plants convert sunlight into glucose using CO₂ and water, occurring in two distinct stages within the chloroplast. The light-dependent stage captures energy and produces ATP, while the Calvin Cycle synthesizes organic molecules."

val dummyChat = listOf(
    ChatMessage("What is the role of chlorophyll in photosynthesis?", true, "10:24"),
    ChatMessage("Chlorophyll is the primary pigment in plants that captures light energy — mainly red (640–680 nm) and blue (430–450 nm) wavelengths. This absorbed energy is used to excite electrons, which power the light reactions. Chlorophyll's green appearance comes from reflecting that wavelength instead of absorbing it.", false, "10:24"),
    ChatMessage("Why is the Calvin Cycle called a 'cycle'?", true, "10:26"),
    ChatMessage("It's called a cycle because the starting molecule (RuBP) is regenerated at the end of each turn. Each cycle fixes one CO₂ molecule, and after 3 turns, one G3P molecule (a 3-carbon sugar) can be used to build glucose. The continuous regeneration of RuBP is what makes it cyclic.", false, "10:27"),
)

// ─── AI Result Screen ─────────────────────────────────────────────────────────
@Composable
fun AIResultScreen(
    onBack: () -> Unit = {},
    onSaveNotes: () -> Unit = {},
    onSetQuiz: () -> Unit = {},
) {
    var activeTab by remember { mutableStateOf(0) }
    var chatInput by remember { mutableStateOf("") }
    val chatMessages = remember { mutableStateListOf(*dummyChat.toTypedArray()) }
    val listState = rememberLazyListState()

    Scaffold(
        containerColor = Black,
        topBar = {
            ResultTopBar(
                onBack        = onBack,
                onSaveNotes   = onSaveNotes,
                onSetQuiz     = onSetQuiz,
            )
        },
        bottomBar = {
            ChatInputBar(
                value         = chatInput,
                onValueChange = { chatInput = it },
                onSend        = {
                    if (chatInput.isNotBlank()) {
                        chatMessages.add(ChatMessage(chatInput.trim(), true, "now"))
                        chatInput = ""
                        // stub AI reply
                        chatMessages.add(ChatMessage("Let me think about that… (AI response placeholder for demo)", false, "now"))
                    }
                },
            )
        },
    ) { padding ->
        LazyColumn(
            state          = listState,
            modifier       = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(bottom = 16.dp),
        ) {
            // ── Subject Header ──
            item {
                SubjectHeader()
                Spacer(Modifier.height(20.dp))
            }

            // ── Tab Row ──
            item {
                ResultTabRow(
                    activeTab = activeTab,
                    onTabSelect = { activeTab = it },
                    modifier  = Modifier.padding(horizontal = 20.dp),
                )
                Spacer(Modifier.height(24.dp))
            }

            // ── Tab Content ──
            when (activeTab) {
                0 -> {
                    // Notes
                    item {
                        SummaryCard(
                            summary  = dummySummary,
                            modifier = Modifier.padding(horizontal = 20.dp),
                        )
                        Spacer(Modifier.height(20.dp))
                    }
                    items(dummyNotePoints) { note ->
                        NotePointRow(
                            note     = note,
                            modifier = Modifier.padding(horizontal = 20.dp),
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                    item { Spacer(Modifier.height(12.dp)) }
                }
                1 -> {
                    // Chat
                    item {
                        ChatDivider("AI Tutor — ask anything about this chapter")
                        Spacer(Modifier.height(12.dp))
                    }
                    items(chatMessages) { msg ->
                        ChatBubble(
                            message  = msg,
                            modifier = Modifier.padding(horizontal = 20.dp),
                        )
                        Spacer(Modifier.height(8.dp))
                    }
                    item { Spacer(Modifier.height(8.dp)) }
                }
            }
        }
    }
}

// ─── Top Bar ──────────────────────────────────────────────────────────────────
@Composable
fun ResultTopBar(
    onBack: () -> Unit,
    onSaveNotes: () -> Unit,
    onSetQuiz: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        RoundIconButton(
            icon               = Icons.Outlined.ArrowBack,
            contentDescription = "Back",
            onClick            = onBack,
            size               = 40.dp,
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            RoundIconButton(
                icon               = Icons.Outlined.BookmarkBorder,
                contentDescription = "Save",
                onClick            = onSaveNotes,
                size               = 40.dp,
            )
            RoundIconButton(
                icon               = Icons.Outlined.Timer,
                contentDescription = "Set quiz",
                onClick            = onSetQuiz,
                size               = 40.dp,
            )
        }
    }
}

// ─── Subject Header ───────────────────────────────────────────────────────────
@Composable
fun SubjectHeader() {
    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
        RetentionBadge(
            text      = "BIOLOGY · 12 PAGES",
            color     = GreenDim,
            textColor = Green,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text  = "Chapter 4:\nPhotosynthesis",
            style = MaterialTheme.typography.headlineLarge,
            color = White,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text  = "Analysed 2 hours ago",
            style = MaterialTheme.typography.bodySmall,
            color = AccentSub,
        )
    }
}

// ─── Tab Row ──────────────────────────────────────────────────────────────────
@Composable
fun ResultTabRow(
    activeTab: Int,
    onTabSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val tabs = listOf("Notes & Summary", "Ask AI")

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface800)
            .padding(4.dp),
    ) {
        tabs.forEachIndexed { index, label ->
            val selected = index == activeTab
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (selected) White else Color.Transparent)
                    .clickable { onTabSelect(index) }
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text  = label,
                    style = MaterialTheme.typography.labelLarge,
                    color = if (selected) Black else AccentSub,
                )
            }
        }
    }
}

// ─── Summary Card ─────────────────────────────────────────────────────────────
@Composable
fun SummaryCard(
    summary: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.verticalGradient(listOf(Surface700, Surface800))
            )
            .border(0.5.dp, White15, RoundedCornerShape(18.dp))
            .padding(18.dp),
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(White15),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector        = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint               = White,
                        modifier           = Modifier.size(14.dp),
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text  = "AI Summary",
                    style = MaterialTheme.typography.titleSmall,
                    color = White70,
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text  = summary,
                style = MaterialTheme.typography.bodyMedium,
                color = White90,
                lineHeight = 22.sp,
            )
        }
    }
}

// ─── Note Point ───────────────────────────────────────────────────────────────
@Composable
fun NotePointRow(
    note: NotePoint,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(12.dp))
            .padding(14.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Text(text = note.emoji, fontSize = 16.sp)
        Spacer(Modifier.width(12.dp))
        Text(
            text  = note.text,
            style = MaterialTheme.typography.bodyMedium,
            color = White70,
        )
    }
}

// ─── Chat Divider ─────────────────────────────────────────────────────────────
@Composable
fun ChatDivider(text: String) {
    Column(
        modifier            = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SubtleDivider(Modifier.padding(horizontal = 20.dp))
        Spacer(Modifier.height(12.dp))
        Text(
            text      = text,
            style     = MaterialTheme.typography.labelSmall,
            color     = AccentSub,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(12.dp))
    }
}

// ─── Chat Bubble ──────────────────────────────────────────────────────────────
@Composable
fun ChatBubble(
    message: ChatMessage,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier              = modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isUser) Arrangement.End else Arrangement.Start,
    ) {
        if (!message.isUser) {
            // AI avatar
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(White15)
                    .align(Alignment.Bottom),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector        = Icons.Outlined.AutoAwesome,
                    contentDescription = null,
                    tint               = White,
                    modifier           = Modifier.size(14.dp),
                )
            }
            Spacer(Modifier.width(8.dp))
        }

        Column(
            modifier    = Modifier.widthIn(max = 280.dp),
            horizontalAlignment = if (message.isUser) Alignment.End else Alignment.Start,
        ) {
            Box(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(
                            topStart     = 18.dp,
                            topEnd       = 18.dp,
                            bottomStart  = if (message.isUser) 18.dp else 4.dp,
                            bottomEnd    = if (message.isUser) 4.dp else 18.dp,
                        )
                    )
                    .background(if (message.isUser) White else Surface700)
                    .padding(horizontal = 14.dp, vertical = 10.dp),
            ) {
                Text(
                    text  = message.text,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (message.isUser) Black else White70,
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text  = message.time,
                style = MaterialTheme.typography.labelSmall,
                color = AccentSub,
            )
        }

        if (message.isUser) {
            Spacer(Modifier.width(8.dp))
            // User avatar
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Surface600)
                    .align(Alignment.Bottom),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "R", style = MaterialTheme.typography.labelMedium, color = White)
            }
        }
    }
}

// ─── Chat Input Bar ───────────────────────────────────────────────────────────
@Composable
fun ChatInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSend: () -> Unit,
) {
    Surface(
        color     = Black,
        tonalElevation = 0.dp,
        modifier  = Modifier.navigationBarsPadding(),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
                .border(0.5.dp, White15, RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .background(Surface800)
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TextField(
                value         = value,
                onValueChange = onValueChange,
                modifier      = Modifier.weight(1f),
                placeholder   = {
                    Text(
                        "Ask a question about this chapter…",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AccentSub,
                    )
                },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor   = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor   = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor        = White,
                    unfocusedTextColor      = White70,
                    cursorColor             = White,
                ),
                textStyle = MaterialTheme.typography.bodyMedium,
            )

            val canSend = value.isNotBlank()
            IconButton(
                onClick  = onSend,
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (canSend) White else Surface600),
            ) {
                Icon(
                    imageVector        = Icons.Outlined.Send,
                    contentDescription = "Send",
                    tint               = if (canSend) Black else AccentSub,
                    modifier           = Modifier.size(18.dp),
                )
            }
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "AI Result Screen",
)
@Composable
fun AIResultScreenPreview() {
    com.retention.app.ui.theme.RetentionTheme {
        AIResultScreen()
    }
}
package com.retention.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.components.*
import com.retention.app.ui.theme.*

// ─── Quiz Timer Screen ────────────────────────────────────────────────────────
@Composable
fun QuizTimerScreen(
    onBack: () -> Unit = {},
    onSave: () -> Unit = {},
) {
    var unit by remember { mutableStateOf("minutes") }        // "minutes" | "hours"
    var sliderValue by remember { mutableStateOf(30f) }        // raw slider value
    var notificationsEnabled by remember { mutableStateOf(true) }
    var selectedDays by remember { mutableStateOf(setOf("Mon", "Tue", "Wed", "Thu", "Fri")) }

    val maxValue = if (unit == "minutes") 120f else 24f
    val minValue = if (unit == "minutes") 5f else 1f

    // Clamp on unit switch
    LaunchedEffect(unit) {
        sliderValue = if (unit == "minutes") 30f else 2f
    }

    val displayValue = sliderValue.toInt()
    val displayLabel = if (unit == "minutes") "$displayValue min" else "$displayValue hr"

    Scaffold(
        containerColor = Black,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RoundIconButton(
                    icon               = Icons.Outlined.ArrowBack,
                    contentDescription = "Back",
                    onClick            = onBack,
                    size               = 40.dp,
                )
                Spacer(Modifier.width(14.dp))
                Column {
                    Text(
                        text  = "Quiz Timer",
                        style = MaterialTheme.typography.headlineSmall,
                        color = White,
                    )
                    Text(
                        text  = "Spaced repetition schedule",
                        style = MaterialTheme.typography.bodySmall,
                        color = AccentSub,
                    )
                }
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(20.dp),
            ) {
                RetentionButton(
                    text     = "SAVE SCHEDULE",
                    onClick  = onSave,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(24.dp))

            // ── Circular Timer Dial ──
            CircularTimerDial(
                value      = sliderValue,
                maxValue   = maxValue,
                label      = displayLabel,
                subLabel   = "quiz interval",
                color      = Amber,
            )

            Spacer(Modifier.height(36.dp))

            // ── Unit Toggle ──
            SectionHeader(title = "INTERVAL UNIT", modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            UnitToggle(
                selected  = unit,
                onSelect  = { unit = it },
            )

            Spacer(Modifier.height(28.dp))

            // ── Slider ──
            SectionHeader(
                title        = "INTERVAL LENGTH",
                trailingText = displayLabel,
                modifier     = Modifier.fillMaxWidth(),
            )
            Spacer(Modifier.height(14.dp))

            Slider(
                value         = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange    = minValue..maxValue,
                steps         = 0,
                colors        = SliderDefaults.colors(
                    thumbColor          = White,
                    activeTrackColor    = White,
                    inactiveTrackColor  = Surface600,
                ),
                modifier      = Modifier.fillMaxWidth(),
            )

            // Min/max labels
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text  = if (unit == "minutes") "5 min" else "1 hr",
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentSub,
                )
                Text(
                    text  = if (unit == "minutes") "120 min" else "24 hr",
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentSub,
                )
            }

            Spacer(Modifier.height(28.dp))

            // ── Days of week ──
            SectionHeader(title = "ACTIVE DAYS", modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(12.dp))
            DaySelector(
                selectedDays = selectedDays,
                onDayToggle  = { day ->
                    selectedDays = if (selectedDays.contains(day))
                        selectedDays - day else selectedDays + day
                },
            )

            Spacer(Modifier.height(28.dp))

            // ── Notifications toggle ──
            NotificationToggleRow(
                enabled   = notificationsEnabled,
                onToggle  = { notificationsEnabled = it },
            )

            Spacer(Modifier.height(24.dp))

            // ── Schedule preview ──
            SchedulePreviewCard(
                interval     = displayLabel,
                daysCount    = selectedDays.size,
                notifications = notificationsEnabled,
            )
        }
    }
}

// ─── Circular Dial ────────────────────────────────────────────────────────────
@Composable
fun CircularTimerDial(
    value: Float,
    maxValue: Float,
    label: String,
    subLabel: String,
    color: Color = Amber,
) {
    val animatedSweep by animateFloatAsState(
        targetValue   = (value / maxValue) * 270f,
        animationSpec = tween(500, easing = FastOutSlowInEasing),
        label         = "sweep",
    )

    Box(
        modifier = Modifier.size(180.dp),
        contentAlignment = Alignment.Center,
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = Stroke(width = 12f, cap = StrokeCap.Round)
            val startAngle = 135f
            // Track
            drawArc(
                color      = Surface600,
                startAngle = startAngle,
                sweepAngle = 270f,
                useCenter  = false,
                style      = stroke,
            )
            // Progress
            drawArc(
                color      = color,
                startAngle = startAngle,
                sweepAngle = animatedSweep,
                useCenter  = false,
                style      = stroke,
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text       = label,
                style      = MaterialTheme.typography.headlineLarge,
                color      = White,
                fontWeight = FontWeight.W700,
            )
            Text(
                text  = subLabel,
                style = MaterialTheme.typography.bodySmall,
                color = AccentSub,
            )
        }
    }
}

// ─── Unit Toggle ──────────────────────────────────────────────────────────────
@Composable
fun UnitToggle(
    selected: String,
    onSelect: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Surface800)
            .padding(4.dp),
    ) {
        listOf("minutes", "hours").forEach { option ->
            val isSelected = selected == option
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(9.dp))
                    .background(if (isSelected) White else Color.Transparent)
                    .clickable { onSelect(option) }
                    .padding(vertical = 11.dp),
                contentAlignment = Alignment.Center,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (option == "minutes") Icons.Outlined.AccessTime
                        else Icons.Outlined.HourglassEmpty,
                        contentDescription = null,
                        tint    = if (isSelected) Black else AccentSub,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text  = option.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isSelected) Black else AccentSub,
                    )
                }
            }
        }
    }
}

// ─── Day Selector ─────────────────────────────────────────────────────────────
@Composable
fun DaySelector(
    selectedDays: Set<String>,
    onDayToggle: (String) -> Unit,
) {
    val days = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        days.forEach { day ->
            val isSelected = selectedDays.contains(day)
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier            = Modifier.clickable { onDayToggle(day) },
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) White else Surface800)
                        .border(
                            0.5.dp,
                            if (isSelected) Color.Transparent else White15,
                            CircleShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text  = day.first().toString(),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isSelected) Black else AccentSub,
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text  = day,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSelected) White70 else AccentSub,
                    fontSize = 9.sp,
                )
            }
        }
    }
}

// ─── Notification Toggle ──────────────────────────────────────────────────────
@Composable
fun NotificationToggleRow(
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(14.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (enabled) GreenDim else Surface600),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector        = Icons.Outlined.Notifications,
                    contentDescription = null,
                    tint               = if (enabled) Green else AccentSub,
                    modifier           = Modifier.size(18.dp),
                )
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text  = "Push Notifications",
                    style = MaterialTheme.typography.titleSmall,
                    color = White,
                )
                Text(
                    text  = if (enabled) "Quiz alerts are on" else "Notifications paused",
                    style = MaterialTheme.typography.bodySmall,
                    color = AccentSub,
                )
            }
        }
        Switch(
            checked         = enabled,
            onCheckedChange = onToggle,
            colors          = SwitchDefaults.colors(
                checkedThumbColor   = Black,
                checkedTrackColor   = White,
                uncheckedThumbColor = AccentSub,
                uncheckedTrackColor = Surface600,
            ),
        )
    }
}

// ─── Schedule Preview Card ────────────────────────────────────────────────────
@Composable
fun SchedulePreviewCard(
    interval: String,
    daysCount: Int,
    notifications: Boolean,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(14.dp))
            .padding(16.dp),
    ) {
        Column {
            Text(
                text  = "SCHEDULE PREVIEW",
                style = MaterialTheme.typography.labelSmall,
                color = AccentSub,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = buildString {
                    append("Quiz every ")
                    append(interval)
                    append(" on $daysCount days/week")
                    if (!notifications) append(" (silent mode)")
                },
                style = MaterialTheme.typography.bodyMedium,
                color = White70,
            )
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "Quiz Timer Screen",
)
@Composable
fun QuizTimerScreenPreview() {
    com.retention.app.ui.theme.RetentionTheme {
        QuizTimerScreen()
    }
}
package com.retention.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.retention.app.ui.components.*
import com.retention.app.ui.theme.*
import kotlin.math.cos
import kotlin.math.sin

// ─── Dummy Data ───────────────────────────────────────────────────────────────
data class SubjectProgress(
    val name: String,
    val completed: Int,
    val total: Int,
    val accuracy: Float,
    val color: Color,
)

val dummySubjectProgress = listOf(
    SubjectProgress("Biology",     8, 10, 0.87f, Green),
    SubjectProgress("Physics",     5,  8, 0.72f, Blue),
    SubjectProgress("Mathematics", 6,  9, 0.90f, Color(0xFFB388FF)),
    SubjectProgress("History",     3,  7, 0.61f, Amber),
    SubjectProgress("Chemistry",   2,  6, 0.55f, Color(0xFFFF7043)),
)

// Weekly quiz scores (Mon–Sun)
val weeklyScores = listOf(68f, 75f, 82f, 70f, 88f, 91f, 85f)
val weekDayLabels = listOf("M", "T", "W", "T", "F", "S", "S")

// ─── Progress Screen ──────────────────────────────────────────────────────────
@Composable
fun ProgressScreen(onBack: () -> Unit = {}) {
    Scaffold(
        containerColor = Black,
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RoundIconButton(
                    icon               = Icons.Outlined.ArrowBack,
                    contentDescription = "Back",
                    onClick            = onBack,
                    size               = 40.dp,
                )
                Spacer(Modifier.width(14.dp))
                Column {
                    Text(
                        text  = "Progress",
                        style = MaterialTheme.typography.headlineSmall,
                        color = White,
                    )
                    Text(
                        text  = "Rohit's learning journey",
                        style = MaterialTheme.typography.bodySmall,
                        color = AccentSub,
                    )
                }
            }
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
        ) {
            Spacer(Modifier.height(8.dp))

            // ── Hero stats row ──
            HeroStatsRow()

            Spacer(Modifier.height(28.dp))

            // ── Streak calendar ──
            SectionHeader(title = "THIS WEEK")
            Spacer(Modifier.height(14.dp))
            WeeklyStreakRow()

            Spacer(Modifier.height(28.dp))

            // ── Bar chart ──
            SectionHeader(title = "QUIZ SCORES — LAST 7 DAYS", trailingText = "avg 80%")
            Spacer(Modifier.height(16.dp))
            BarChart(
                scores = weeklyScores,
                labels = weekDayLabels,
            )

            Spacer(Modifier.height(28.dp))

            // ── Ring chart ──
            SectionHeader(title = "OVERALL ACCURACY")
            Spacer(Modifier.height(16.dp))
            OverallAccuracyRing(accuracy = 0.78f)

            Spacer(Modifier.height(28.dp))

            // ── Subject progress ──
            SectionHeader(title = "BY SUBJECT")
            Spacer(Modifier.height(14.dp))
            dummySubjectProgress.forEach { subject ->
                SubjectProgressRow(subject = subject)
                Spacer(Modifier.height(12.dp))
            }

            Spacer(Modifier.height(24.dp))

            // ── Achievement badges ──
            SectionHeader(title = "ACHIEVEMENTS")
            Spacer(Modifier.height(14.dp))
            AchievementsRow()

            Spacer(Modifier.height(40.dp))
        }
    }
}

// ─── Hero Stats ───────────────────────────────────────────────────────────────
@Composable
fun HeroStatsRow() {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        StatCard(
            label       = "Chapters Done",
            value       = "24",
            accentColor = White,
            modifier    = Modifier.weight(1f),
        )
        StatCard(
            label       = "Study Streak",
            value       = "7",
            unit        = "days",
            accentColor = Amber,
            modifier    = Modifier.weight(1f),
        )
        StatCard(
            label       = "Quiz Accuracy",
            value       = "78",
            unit        = "%",
            accentColor = Green,
            modifier    = Modifier.weight(1f),
        )
    }
}

// ─── Weekly Streak Row ────────────────────────────────────────────────────────
@Composable
fun WeeklyStreakRow() {
    // true = studied, false = missed
    val days = listOf(
        Triple("Mon", true, "Bio"),
        Triple("Tue", true, "Phy"),
        Triple("Wed", true, "Math"),
        Triple("Thu", true, "Hist"),
        Triple("Fri", true, "Bio"),
        Triple("Sat", true, "Chem"),
        Triple("Sun", false, ""),
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(16.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        days.forEach { (day, studied, subject) ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                day == "Sun" -> Surface700
                                studied -> Green.copy(alpha = 0.15f)
                                else -> Surface700
                            }
                        )
                        .border(
                            0.5.dp,
                            when {
                                day == "Sun" -> White08
                                studied -> Green.copy(alpha = 0.4f)
                                else -> White08
                            },
                            CircleShape,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    if (studied && day != "Sun") {
                        Text(text = "✓", color = Green, fontSize = 14.sp, fontWeight = FontWeight.W700)
                    } else {
                        Text(
                            text  = "–",
                            color = AccentSub,
                            fontSize = 14.sp,
                        )
                    }
                }
                Spacer(Modifier.height(5.dp))
                Text(
                    text  = day.take(1),
                    style = MaterialTheme.typography.labelSmall,
                    color = AccentSub,
                )
            }
        }
    }
}

// ─── Bar Chart ────────────────────────────────────────────────────────────────
@Composable
fun BarChart(
    scores: List<Float>,
    labels: List<String>,
    maxValue: Float = 100f,
    barColor: Color = Blue,
    height: Dp = 140.dp,
) {
    val animatedScores = scores.map { score ->
        val animatable by remember { mutableStateOf(Animatable(0f)) }
        LaunchedEffect(score) { animatable.animateTo(score, tween(700, easing = FastOutSlowInEasing)) }
        animatable.value
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(16.dp))
            .padding(16.dp),
    ) {
        Row(
            modifier              = Modifier.fillMaxWidth().height(height),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.Bottom,
        ) {
            animatedScores.forEachIndexed { i, score ->
                val fraction = score / maxValue
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier            = Modifier.weight(1f),
                ) {
                    // Score label at top of bar
                    Text(
                        text  = if (scores[i] > 0) "${scores[i].toInt()}" else "",
                        style = MaterialTheme.typography.labelSmall,
                        color = White70,
                        fontSize = 9.sp,
                    )
                    Spacer(Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.6f)
                            .fillMaxHeight(fraction)
                            .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                            .background(
                                if (score == scores.max()) barColor
                                else barColor.copy(alpha = 0.45f)
                            ),
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text  = labels.getOrElse(i) { "" },
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentSub,
                    )
                }
            }
        }
    }
}

// ─── Accuracy Ring ────────────────────────────────────────────────────────────
@Composable
fun OverallAccuracyRing(accuracy: Float) {
    val animatedAccuracy by animateFloatAsState(
        targetValue   = accuracy,
        animationSpec = tween(900, easing = FastOutSlowInEasing),
        label         = "accuracy",
    )

    Row(
        modifier              = Modifier.fillMaxWidth(),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(24.dp),
    ) {
        Box(
            modifier         = Modifier.size(100.dp),
            contentAlignment = Alignment.Center,
        ) {
            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                val stroke = Stroke(width = 10f, cap = StrokeCap.Round)
                drawArc(Surface600, -90f, 360f, false, style = stroke)
                drawArc(Green, -90f, animatedAccuracy * 360f, false, style = stroke)
            }
            Text(
                text  = "${(accuracy * 100).toInt()}%",
                style = MaterialTheme.typography.headlineSmall,
                color = White,
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            LegendItem(color = Green, label = "Correct answers", value = "78%")
            LegendItem(color = Surface600, label = "Incorrect / skipped", value = "22%")
            LegendItem(color = Blue, label = "Best subject: Math", value = "90%")
        }
    }
}

@Composable
fun LegendItem(color: Color, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color),
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text  = label,
            style = MaterialTheme.typography.bodySmall,
            color = AccentSub,
            modifier = Modifier.weight(1f),
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text  = value,
            style = MaterialTheme.typography.labelMedium,
            color = White70,
        )
    }
}

// ─── Subject Progress Row ─────────────────────────────────────────────────────
@Composable
fun SubjectProgressRow(subject: SubjectProgress) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(14.dp))
            .padding(14.dp),
    ) {
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment     = Alignment.CenterVertically,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(subject.color),
                )
                Spacer(Modifier.width(10.dp))
                Text(
                    text  = subject.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = White,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text  = "${subject.completed}/${subject.total}",
                        style = MaterialTheme.typography.labelMedium,
                        color = White70,
                    )
                    Text(
                        text  = "chapters",
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentSub,
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text  = "${(subject.accuracy * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = subject.color,
                    )
                    Text(
                        text  = "accuracy",
                        style = MaterialTheme.typography.labelSmall,
                        color = AccentSub,
                    )
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        RetentionProgressBar(
            progress = subject.completed.toFloat() / subject.total,
            color    = subject.color,
            height   = 3.dp,
        )
    }
}

// ─── Achievements ─────────────────────────────────────────────────────────────
data class Achievement(val emoji: String, val label: String, val unlocked: Boolean)

val achievements = listOf(
    Achievement("🔥", "7-Day Streak", true),
    Achievement("🏆", "First Quiz", true),
    Achievement("⚡", "Speed Reader", true),
    Achievement("🎯", "Accuracy Pro", false),
    Achievement("📚", "Chapter Master", false),
    Achievement("🌟", "Top Scorer", false),
)

@Composable
fun AchievementsRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Surface800)
            .border(0.5.dp, White08, RoundedCornerShape(16.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceAround,
    ) {
        achievements.forEach { ach ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (ach.unlocked) White15 else Surface700
                        )
                        .border(
                            0.5.dp,
                            if (ach.unlocked) White40 else White08,
                            RoundedCornerShape(12.dp),
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text  = if (ach.unlocked) ach.emoji else "🔒",
                        fontSize = 18.sp,
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text      = ach.label,
                    style     = MaterialTheme.typography.labelSmall,
                    color     = if (ach.unlocked) White70 else AccentSub,
                    textAlign = TextAlign.Center,
                    fontSize  = 8.sp,
                    modifier  = Modifier.width(44.dp),
                )
            }
        }
    }
}

// ─── Preview ──────────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "Progress Screen",
)
@Composable
fun ProgressScreenPreview() {
    com.retention.app.ui.theme.RetentionTheme {
        ProgressScreen()
    }
}
package com.retention.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.retention.app.ui.screens.*
import com.retention.app.ui.theme.RetentionTheme

// ─── App Navigation ───────────────────────────────────────────────────────────
enum class Screen {
    AUTH,
    HOME,
    AI_RESULT,
    QUIZ_TIMER,
    PROGRESS,
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetentionTheme {
                RetentionApp()
            }
        }
    }
}

@Composable
fun RetentionApp() {
    var currentScreen by remember { mutableStateOf(Screen.AUTH) }

    AnimatedContent(
        targetState = currentScreen,
        transitionSpec = {
            if (targetState.ordinal > initialState.ordinal) {
                slideInHorizontally(tween(280)) { it } + fadeIn(tween(200)) togetherWith
                    slideOutHorizontally(tween(280)) { -it / 4 } + fadeOut(tween(180))
            } else {
                slideInHorizontally(tween(280)) { -it / 4 } + fadeIn(tween(200)) togetherWith
                    slideOutHorizontally(tween(280)) { it } + fadeOut(tween(180))
            }
        },
        label = "screenTransition",
    ) { screen ->
        when (screen) {
            Screen.AUTH -> AuthScreen(
                onLoginSuccess  = { currentScreen = Screen.HOME },
                onSignupSuccess = { currentScreen = Screen.HOME },
            )
            Screen.HOME -> HomeScreen(
                onCaptureClick  = { currentScreen = Screen.AI_RESULT },
                onUploadClick   = { currentScreen = Screen.AI_RESULT },
                onItemClick     = { currentScreen = Screen.AI_RESULT },
                onProgressClick = { currentScreen = Screen.PROGRESS },
                onQuizClick     = { currentScreen = Screen.QUIZ_TIMER },
            )
            Screen.AI_RESULT -> AIResultScreen(
                onBack     = { currentScreen = Screen.HOME },
                onSetQuiz  = { currentScreen = Screen.QUIZ_TIMER },
            )
            Screen.QUIZ_TIMER -> QuizTimerScreen(
                onBack = { currentScreen = Screen.HOME },
                onSave = { currentScreen = Screen.HOME },
            )
            Screen.PROGRESS -> ProgressScreen(
                onBack = { currentScreen = Screen.HOME },
            )
        }
    }
}

// ─── App Preview ──────────────────────────────────────────────────────────────
@Preview(
    showBackground = true,
    backgroundColor = 0xFF0A0A0A,
    widthDp = 390,
    heightDp = 844,
    name = "Full App – Auth Entry",
)
@Composable
fun RetentionAppPreview() {
    RetentionTheme {
        RetentionApp()
    }
}
