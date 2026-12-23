package com.lucasdpm.cogislink.ui.components.utils.buttons

import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.lucasdpm.cogislink.R
import com.lucasdpm.cogislink.ui.theme.OffWhite
import com.lucasdpm.cogislink.ui.theme.Red

@Composable
fun DeleteButton(
    size: Int = 32,
    onClick: () -> Unit,
) {
    NeonFAB(
        icon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_delete),
                contentDescription = null,
                tint = Red
            )
        },
        size = size.dp,
        neonColor = Red,
        initialBackgroundColor = OffWhite,
        finalBackgroundColor = OffWhite,
        onClick = onClick,
    )
}