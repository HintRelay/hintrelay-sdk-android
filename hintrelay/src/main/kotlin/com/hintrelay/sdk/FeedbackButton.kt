package com.hintrelay.sdk

import android.content.Context
import android.widget.Button as AndroidButton
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FeedbackButton(
    project: HintRelayProject,
    label: String,
    modifier: Modifier = Modifier,
    onOpen: (HintRelayProject) -> Unit,
) {
    Button(onClick = { onOpen(project) }, modifier = modifier) {
        Text(label)
    }
}

fun feedbackButton(
    context: Context,
    project: HintRelayProject,
    label: String,
    onOpen: (HintRelayProject) -> Unit,
): AndroidButton = AndroidButton(context).apply {
    text = label
    setOnClickListener { onOpen(project) }
}
