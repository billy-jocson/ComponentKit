package com.example.componentkit.ui.components

enum class Status { Pending, Active, Done }

@Composable
fun StatusChip(status: Status, modifier: Modifier = Modifier) {
    val container = when (status) {
        Status.Pending -> MaterialTheme.colorScheme.secondaryContainer
        Status.Active -> MaterialTheme.colorScheme.primaryContainer
        Status.Done -> MaterialTheme.colorScheme.tertiaryContainer
    }
    Surface(
        color = container,
        contentColor = contentColorFor(container),
        shape = CircleShape,
        modifier = modifier
    ) {
        Text(
            text = status.name,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}