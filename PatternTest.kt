object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        for (text in listOf("", "hello", "日本語")) {
            val encoded = compress(text)
            val decoded = java.util.zip.GZIPInputStream(encoded.inputStream()).use { it.readBytes() }
            check(decoded.toString(Charsets.UTF_8) == text)
        }
        println("Tests passed")
    }
}
