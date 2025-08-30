import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.api.assertThrows

class FirstTest {
    @Test
    fun firstTest() {
        assert(true)
        assertAll(
            { 3 + 7 },
            { 5 + 5 },
        )
        assertThrows<Exception> { throw Exception() }
    }
}