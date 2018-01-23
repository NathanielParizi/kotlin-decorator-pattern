import java.io.ByteArrayOutputStream
import java.util.zip.GZIPOutputStream

fun compress(text: String): ByteArray {
    val sink = ByteArrayOutputStream()
    GZIPOutputStream(sink).buffered().use { it.write(text.toByteArray(Charsets.UTF_8)) }
    return sink.toByteArray()
}

fun main() {
    println(compress("hello").first().toInt() and 255)
}
