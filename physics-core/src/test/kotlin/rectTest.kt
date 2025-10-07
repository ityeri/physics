import com.github.ityeri.physics.math.Rect
import com.github.ityeri.physics.math.Vector2

fun main() {
    val rect = Rect(Vector2(), Vector2(10.0, -10.0))

    println("${rect.minX}, ${rect.minY}, ${rect.maxX}, ${rect.maxY}")
    println(Vector2(10.0, -10.0) in rect)
}
