import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
//Integer
class IntegerDecodeTests {

    @Test
    void decodesPlainDecimal() {
        assertEquals(123, Integer.decode("123"));
    }

    @Test
    void decodesNegativeNumber() {
        assertEquals(-10, Integer.decode("-10"));
    }

    @Test
    void decodesPositiveSign() {
        assertEquals(10, Integer.decode("+10"));
    }

    @Test
    void decodesHexWith0x() {
        assertEquals(31, Integer.decode("0x1F"));
        assertEquals(31, Integer.decode("0X1F"));
    }

    @Test
    void decodesHexWithHash() {
        assertEquals(255, Integer.decode("#FF"));
    }

    @Test
    void decodesOctal() {
        assertEquals(8, Integer.decode("010"));
    }

    @Test
    void decodesSingleZeroAsDecimal() {
        assertEquals(0, Integer.decode("0"));
    }

    @Test
    void emptyStringThrows() {
        assertThrows(NumberFormatException.class, () -> Integer.decode(""));
    }

    @Test
    void doubleSignThrows() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("--5"));
        assertThrows(NumberFormatException.class, () -> Integer.decode("0x-5"));
    }

    @Test
    void minValueIsDecodedViaCatchBranch() {
        assertEquals(Integer.MIN_VALUE, Integer.decode("-2147483648"));
    }

    @Test
    void overflowThrows() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("2147483648"));
    }

    @Test
    void invalidCharactersThrow() {
        assertThrows(NumberFormatException.class, () -> Integer.decode("abc"));
    }

    @Test
    void nullThrowsNpe() {
        assertThrows(NullPointerException.class, () -> Integer.decode(null));
    }
}