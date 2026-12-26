package com.example.news24

data class Country(val name: String, val code: String) {
    override fun toString() = name
}

val COUNTRIES = listOf(
    Country("Argentina", "ar"),
    Country("Australia", "au"),
    Country("Austria", "at"),
    Country("Belgium", "be"),
    Country("Brazil", "br"),
    Country("Bulgaria", "bg"),
    Country("Canada", "ca"),
    Country("China", "cn"),
    Country("Colombia", "co"),
    Country("Cuba", "cu"),
    Country("Czech Republic", "cz"),
    Country("Egypt", "eg"),
    Country("France", "fr"),
    Country("Germany", "de"),
    Country("Greece", "gr"),
    Country("Hong Kong", "hk"),
    Country("Hungary", "hu"),
    Country("India", "in"),
    Country("Indonesia", "id"),
    Country("Ireland", "ie"),
    Country("Israel", "il"),
    Country("Italy", "it"),
    Country("Japan", "jp"),
    Country("Latvia", "lv"),
    Country("Lithuania", "lt"),
    Country("Malaysia", "my"),
    Country("Mexico", "mx"),
    Country("Morocco", "ma"),
    Country("Netherlands", "nl"),
    Country("New Zealand", "nz"),
    Country("Nigeria", "ng"),
    Country("Norway", "no"),
    Country("Philippines", "ph"),
    Country("Poland", "pl"),
    Country("Portugal", "pt"),
    Country("Romania", "ro"),
    Country("Russia", "ru"),
    Country("Saudi Arabia", "sa"),
    Country("Serbia", "rs"),
    Country("Singapore", "sg"),
    Country("Slovakia", "sk"),
    Country("Slovenia", "si"),
    Country("South Africa", "za"),
    Country("South Korea", "kr"),
    Country("Sweden", "se"),
    Country("Switzerland", "ch"),
    Country("Taiwan", "tw"),
    Country("Thailand", "th"),
    Country("Turkey", "tr"),
    Country("Ukraine", "ua"),
    Country("United Arab Emirates", "ae"),
    Country("United Kingdom", "gb"),
    Country("United States", "us"),
    Country("Venezuela", "ve")
)

/** [search] is what to look for in countries that have no headlines of their own. */
enum class Category(val label: Int, val search: String) {
    TECHNOLOGY(R.string.technology, "technology OR tech OR AI"),
    BUSINESS(R.string.business, "business OR economy OR market"),
    SPORTS(R.string.sports, "sports OR football OR cricket"),
    ENTERTAINMENT(R.string.entertainment, "film OR music OR celebrity"),
    SCIENCE(R.string.science, "science OR space OR research"),
    HEALTH(R.string.health, "health OR medicine OR hospital"),
    GENERAL(R.string.general, "government OR people OR city")
}
