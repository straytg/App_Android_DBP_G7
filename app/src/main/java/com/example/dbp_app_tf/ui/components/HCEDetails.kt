package com.example.dbp_app_tf.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dbp_app_tf.ui.theme.*

@Composable
fun HCEDetailItem(label: String, value: String, icon: @Composable (() -> Unit)? = null, isLast: Boolean = false) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Row(modifier = Modifier.width(140.dp), verticalAlignment = Alignment.CenterVertically) {
                if (icon != null) { icon(); Spacer(modifier = Modifier.width(8.dp)) }
                Text(label, color = HCETextSecondary, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            }
            Text(value, color = HCETextPrimary, fontSize = 15.sp, modifier = Modifier.weight(1f))
        }
        if (!isLast) HorizontalDivider(color = HCEBorder)
    }
}