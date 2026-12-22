private fun PlayerPicker(label: String, selected: Player, onSelect: (Player) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text("$label: ${selected.name}")
        }
        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            samplePlayers.forEach { p ->
                DropdownMenuItem(text = { Text("${p.name} (${p.position})") },
                    onClick = { onSelect(p); expanded = false })
            }
        }
    }
}

@Composable
private fun StatRow(label: String, a: Int, b: Int) {
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF172235))) {
        Column(Modifier.padding(12.dp)) {
            Text(label, fontWeight = FontWeight.Bold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("$a")
                Text("مقابل")
                Text("$b")
            }
        }
    }
}

@Composable
private fun FormationScreen(panel: Color, accent: Color) {
    Text("خطة 4-3-3", fontSize = 20.sp, fontWeight = FontWeight.Bold)
    Spacer(Modifier.height(12.dp))
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF14523F)),
        shape = RoundedCornerShape(18.dp)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            listOf("جناح أيسر     مهاجم     جناح أيمن", "وسط أيسر   ارتكاز   وسط أيمن",
                "ظهير أيسر   قلب دفاع   قلب دفاع   ظهير أيمن", "حارس مرمى").forEach { line ->
                Text(line, Modifier.padding(vertical = 13.dp), color = Color.White,
                    fontWeight = FontWeight.Bold)
            }
        }
    }
    Spacer(Modifier.height(10.dp))
    Text("هذه واجهة أولية؛ إضافة اللاعبين إلى مراكز الخطة قيد التطوير.",
        color = Color.LightGray, fontSize = 13.sp)
}
