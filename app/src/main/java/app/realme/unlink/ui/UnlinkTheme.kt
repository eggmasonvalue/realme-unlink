package app.realme.unlink.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Typography
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.realme.unlink.R

private val BaseFlexVariation = FontVariation.Settings(
    FontVariation.Setting("ROND", 100f),
)

private fun googleSansFlex(weight: FontWeight): Font = Font(
    resId = R.font.google_sans_flex,
    weight = weight,
    variationSettings = BaseFlexVariation.merge(
        FontVariation.weight(weight.weight),
    ),
)

/** Bundled variable Google Sans Flex from google/fonts; see res/raw/google_sans_flex_ofl.txt. */
private val GoogleSansFlex = FontFamily(
    googleSansFlex(FontWeight.Normal),
    googleSansFlex(FontWeight.Medium),
    googleSansFlex(FontWeight.SemiBold),
    googleSansFlex(FontWeight.Bold),
)

/** Keep the bundled license discoverable in the packaged resources. */
@Suppress("unused")
private val GoogleSansFlexLicense = R.raw.google_sans_flex_ofl

/** Distinct rounded Google Sans Flex style for the connected device name. */
val DeviceNameTextStyle = TextStyle(
    fontFamily = FontFamily(
        Font(
            resId = R.font.google_sans_flex,
            weight = FontWeight.Medium,
            variationSettings = BaseFlexVariation.merge(
                FontVariation.weight(FontWeight.Medium.weight),
            ),
        ),
    ),
    fontWeight = FontWeight.Medium,
    fontSize = 18.sp,
    lineHeight = 23.sp,
    letterSpacing = 0.sp,
)

private val UnlinkTypography = Typography(GoogleSansFlex).let { base ->
    base.copy(
        titleMediumEmphasized = base.titleMediumEmphasized.copy(
            fontSize = 17.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.SemiBold,
        ),
        labelLargeEmphasized = base.labelLargeEmphasized.copy(
            fontWeight = FontWeight.SemiBold,
        ),
    )
}

@Composable
fun UnlinkTheme(content: @Composable () -> Unit) {
    val dark = isSystemInDarkTheme()
    val context = LocalContext.current
    val colors = if (dark) {
        dynamicDarkColorScheme(context)
    } else {
        dynamicLightColorScheme(context)
    }

    MaterialExpressiveTheme(
        colorScheme = colors,
        motionScheme = MotionScheme.expressive(),
        typography = UnlinkTypography,
        content = content,
    )
}
