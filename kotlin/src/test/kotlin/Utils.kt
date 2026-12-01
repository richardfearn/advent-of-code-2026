import java.nio.file.Path
import kotlin.io.path.readLines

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
}
