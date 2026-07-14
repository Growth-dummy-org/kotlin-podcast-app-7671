// Kotlin podcast application (build variant 1)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Podcast(val id: Int, val name: String, val tags: String? = null)

fun main() {
    val items = mutableListOf<Podcast>()
    items.add(Podcast(1, "first"))

    val first: Podcast? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
