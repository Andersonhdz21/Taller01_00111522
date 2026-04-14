package com.pdm0126.taller01_00111522

data class Question(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val funFact: String
)

val quizQuestions = listOf(
    Question(
        id = 1,
        question = "¿Cuál fue el primer dispositivo Android en venderse comercialmente?",
        options = listOf("HTC Dream (T-Mobile G1)",
            "Motorola Droid",
            "Samsung Galaxy S",
            "HTC Hero"),
        correctAnswer = "HTC Dream (T-Mobile G1)",
        funFact = "El HTC Dream fue lanzado en octubre de 2008, tenía teclado físico deslizable " +
                "y apenas 192 MB de RAM. Es conocido tambien pues se parece al teléfono usado " +
                "en la serie Zoey 101."
    ),
    Question(
        id = 2,
        question = "¿A qué productos estaba enfocado inicialmente el sistema Android?",
        options = listOf("Celulares",
            "Cámaras",
            "Hogar Inteligente",
            "Autos"),
        correctAnswer = "Cámaras",
        funFact = "Inicialmente fue pensado para cámaras y asi poder incluir funciones como " +
                "geolocalizacion y almacenamiento en la nube. El problema era que ese mercado " +
                "era muy pequeño."
    ),
    Question(
        id = 3,
        question = "¿Quién fue quien salvó a la empresa de la bancarrota con una " +
                "donación en efectivo??",
        options = listOf("Steve Pearlman",
            "Steve Jobs",
            "Jeff Bezos",
            "Sam Altman"),
        correctAnswer = "Steve Pearlman",
        funFact = "Steve Pearlman fue quien donó $10,000 en efectivo, sin pedir acciones a cambio " +
                "salvando asi el proyecto, en ese momento el enfoque cambió a los celulares."
    )
)