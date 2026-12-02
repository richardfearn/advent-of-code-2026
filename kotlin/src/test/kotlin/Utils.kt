import java.nio.file.Path
import kotlin.io.path.readLines
import kotlin.io.path.readText

object Utils {

    fun resourceLines(filename: String): List<String> =
        this::class.java
            .getResourceAsStream(filename)
            ?.bufferedReader()
            ?.readLines()!!

    fun fileLines(filename: String): List<String> =
        Path
            .of(filename)
            .readLines()

    fun fileLine(filename: String): String =
        Path
            .of(filename)
            .readText()
            .trimEnd()
}
