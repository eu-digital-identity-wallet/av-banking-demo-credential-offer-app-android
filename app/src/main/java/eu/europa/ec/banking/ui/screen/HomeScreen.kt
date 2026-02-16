package eu.europa.ec.banking.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.europa.ec.banking.R
import eu.europa.ec.banking.ui.theme.BankingSampleAppTheme
import eu.europa.ec.banking.ui.theme.NavyDark
import eu.europa.ec.banking.ui.theme.PhoneFrameGray
import eu.europa.ec.banking.ui.theme.PhoneScreenBackground
import eu.europa.ec.banking.ui.theme.PrimaryBlue
import eu.europa.ec.banking.ui.theme.SubtitleGray

@Composable
fun HomeScreen(
    onAddToAvApp: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopBar()
        Content(
            modifier = Modifier.weight(1f), onAddButtonClicked = onAddToAvApp
        )
    }
}

@Composable
private fun TopBar() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 20.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_bank_logo_and_name),
                contentDescription = stringResource(R.string.bank_name),
                modifier = Modifier.height(56.dp)
            )
        }
    }
}

@Composable
private fun Content(
    modifier: Modifier = Modifier, onAddButtonClicked: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(0.15f))

        HeadingSection()

        Spacer(modifier = Modifier.weight(0.1f))

        TransferIllustration()

        Spacer(modifier = Modifier.weight(0.2f))

        AddButton(onClick = onAddButtonClicked)

        Spacer(
            modifier = Modifier
                .windowInsetsPadding(WindowInsets.navigationBars)
                .height(16.dp)
        )
    }
}

@Composable
private fun HeadingSection() {
    val headingText = buildAnnotatedString {
        withStyle(SpanStyle(fontWeight = FontWeight.Normal)) {
            append(stringResource(R.string.home_heading_prefix))
        }
        withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
            append(stringResource(R.string.home_heading_suffix))
        }
    }

    Text(
        text = headingText,
        style = MaterialTheme.typography.headlineLarge,
        color = NavyDark,
        textAlign = TextAlign.Center
    )

    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = stringResource(R.string.home_subtitle),
        style = MaterialTheme.typography.bodyLarge,
        color = SubtitleGray,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun TransferIllustration() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {
        ShieldIcon()
        Spacer(modifier = Modifier.width(8.dp))
        ArrowIcon()
        Spacer(modifier = Modifier.width(8.dp))
        PhoneIcon()
    }
}

@Composable
private fun ShieldIcon() {
    Image(
        painter = painterResource(id = R.drawable.ic_bank_logo),
        contentDescription = stringResource(R.string.bank_name),
        modifier = Modifier.height(96.dp)
    )
}

@Composable
private fun ArrowIcon() {
    Image(
        painter = painterResource(id = R.drawable.ic_blue_right_arrow),
        contentDescription = null,
        modifier = Modifier.size(width = 50.dp, height = 30.dp)
    )
}

@Composable
private fun PhoneIcon() {
    val phoneGray = PhoneFrameGray
    val screenBg = PhoneScreenBackground

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(80.dp)
            .background(
                color = phoneGray, shape = RoundedCornerShape(12.dp)
            )
            .padding(2.dp)
            .background(
                color = screenBg, shape = RoundedCornerShape(12.dp)
            )
            .padding(12.dp)

    ) {

        Image(
            painter = painterResource(id = R.drawable.ic_av_logo_plain),
            contentDescription = stringResource(R.string.illustration_av_app_logo_description),
            modifier = Modifier.height(96.dp)
        )

        Text(
            text = stringResource(R.string.illustration_av_app_label),
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = 13.sp, lineHeight = 16.sp, fontWeight = FontWeight.Bold
            ),
            color = PrimaryBlue,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
private fun AddButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = PrimaryBlue, contentColor = Color.White
        )
    ) {
        Text(
            text = stringResource(R.string.home_button_label),
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    BankingSampleAppTheme {
        HomeScreen()
    }
}
