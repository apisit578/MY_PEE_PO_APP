package com.example.mypeepoapp.model

import androidx.compose.ui.graphics.Color

data class PeepoFlavor(
    val id: String,
    val nameTh: String,
    val nameEn: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val description: String,
    val sweetnessLevel: Int, // 1 to 5
    val sournessLevel: Int,  // 1 to 5
    val emoji: String,
    val tagLine: String
) {
    companion object {
        val ALL_FLAVORS = listOf(
            PeepoFlavor(
                id = "strawberry",
                nameTh = "รสสตรอเบอร์รี่",
                nameEn = "Strawberry",
                primaryColor = Color(0xFFFF3B5C),
                secondaryColor = Color(0xFFFF8DA1),
                description = "รสยอดฮิตสีแดงสดใส หวานอมเปรี้ยว แกะฝาแล้วกลิ่นหอมฟุ้ง!",
                sweetnessLevel = 5,
                sournessLevel = 3,
                emoji = "🍓",
                tagLine = "คลาสสิกตลอดกาล หวานฉ่ำโดนใจ!"
            ),
            PeepoFlavor(
                id = "apple",
                nameTh = "รสแอปเปิ้ล",
                nameEn = "Green Apple",
                primaryColor = Color(0xFF4CAF50),
                secondaryColor = Color(0xFF9CCC65),
                description = "สีเขียวมรกต สดชื่น กรุบกรอบ หอมกลิ่นแอปเปิ้ลเขียวแท้ๆ",
                sweetnessLevel = 4,
                sournessLevel = 4,
                emoji = "🍏",
                tagLine = "สดชื่น ตื่นเต็มตา!"
            ),
            PeepoFlavor(
                id = "pineapple",
                nameTh = "รสสับปะรด",
                nameEn = "Pineapple",
                primaryColor = Color(0xFFFFB300),
                secondaryColor = Color(0xFFFFE082),
                description = "สีเหลืองสดใส ได้รสสับปะรดเต็มคำ หวานซ่อนเปรี้ยวอย่างลงตัว",
                sweetnessLevel = 4,
                sournessLevel = 4,
                emoji = "🍍",
                tagLine = "เปรี้ยวหวานซ่า ถึงใจ!"
            ),
            PeepoFlavor(
                id = "grape",
                nameTh = "รสองุ่น",
                nameEn = "Grape",
                primaryColor = Color(0xFF8E24AA),
                secondaryColor = Color(0xFFCE93D8),
                description = "สีม่วงเข้มข้น หอมกลิ่นองุ่นกาบเบอร์รี่ แกะแล้วฟินสุดๆ",
                sweetnessLevel = 5,
                sournessLevel = 2,
                emoji = "🍇",
                tagLine = "หอมองุ่นเข้มข้น หวานละมุน!"
            ),
            PeepoFlavor(
                id = "orange",
                nameTh = "รสส้ม",
                nameEn = "Orange",
                primaryColor = Color(0xFFFB8C00),
                secondaryColor = Color(0xFFFFCC80),
                description = "รสส้มจี๊ดจ๊าด สีส้มสดใส เติมความสดชื่นได้ตลอดวัน",
                sweetnessLevel = 3,
                sournessLevel = 5,
                emoji = "🍊",
                tagLine = "ส้มจี๊ดจ๊าด มีชีวิตชีวา!"
            )
        )
    }
}
