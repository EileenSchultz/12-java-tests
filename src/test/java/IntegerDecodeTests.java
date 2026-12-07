import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
//Integer
class IntegerDecodeTests {

    @Test
    void test_number() {
        assertEquals(123, Integer.decode("123"));
    }

    @Test
    void test_negativ() {
        assertEquals(-10, Integer.decode("-10"));
    }

    @Test
    void test_negativ_true(){
        assertTrue(Integer.decode("-1") < 0);
    }

    @Test
    void just_testing_assert(){
        assertNotEquals(-10, Integer.decode("0"));
    }

    @Test
    void test_positive() {
        assertEquals(10, Integer.decode("+10"));
    }

    @Test
    void test_0x() {
        assertEquals(31, Integer.decode("0x1F"));
        assertEquals(31, Integer.decode("0X1F"));
    }

    @Test
    void test_Hash() {
        assertEquals(255, Integer.decode("#FF"));
    }

    @Test
    void test_octal() {
        assertEquals(8, Integer.decode("010"));
    }

    @Test
    void test_just_zero() {
        assertEquals(0, Integer.decode("0"));
    }

    @Test
    void test_empty(){
        assertThrows(NumberFormatException.class, () -> Integer.decode(""));
    }

    @Test
    void test_double_strange_sign() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("--5"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0x-5"));
    }

    @Test
    void test_minvalue_integer() {
        assertEquals(Integer.MIN_VALUE, Integer.decode("-2147483648"));
    }

    @Test
    void test_overflow() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("985236541264"));
    }

    @Test
    void test_invalid_Characters() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("abc"));
    }
}