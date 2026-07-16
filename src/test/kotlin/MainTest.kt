import kotlin.test.Test
import kotlin.test.assertEquals

class MainTest {
    @Test
    fun testGreet() {
        assertEquals("Hello, Woowahan! Drone CI is working.", greet("Woowahan"))
    }
}
