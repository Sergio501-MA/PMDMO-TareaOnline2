package com.example.tareanonline

// Lista de webs compartida entre los ejercicios 2 y 3
object DatosWebs {
    val webs = mutableListOf(
        Web("Android Developers", "https://developer.android.com",
            "Documentación oficial de Android: guías, API y ejemplos.",
            "support@google.com", R.drawable.icon_web1),
        Web("Kotlin by JetBrains", "https://kotlinlang.org",
            "Web oficial de Kotlin: documentación, tutoriales y novedades del lenguaje.",
            "info@kotlinlang.org", R.drawable.icon_web2),
        Web("Android Developers Blog", "https://android-developers.googleblog.com",
            "Blog oficial con noticias y novedades del desarrollo en Android.",
            "androidblog@google.com", R.drawable.icon_web3),
        Web("Android Authority", "https://www.androidauthority.com",
            "Noticias, tutoriales y reviews sobre Android.",
            "contact@androidauthority.com", R.drawable.icon_web4),
        Web("Stack Overflow (Android)", "https://stackoverflow.com/questions/tagged/android",
            "Preguntas y respuestas sobre programación Android.",
            "team@stackoverflow.com", R.drawable.icon_web1)
    )
}
