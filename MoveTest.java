import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoveTest {

    @Test
    // Tests  if e2 is converted to (7,5).
    public void testValidMoveParsing() {
        Move move = new Move("e2");

        assertTrue(move.valid_format, "e2 has not valid format");
        assertEquals(7, move.x, "'2' must become 7");
        assertEquals(5, move.y, "'e' must become 5");
    }

    @Test
    // Tests if z9 has not valid format.
    public void testInvalidMoveParsing() {
        Move move = new Move("z9");

        assertFalse(move.valid_format, "z9 must not have valid format");
    }

    @Test
    // Tests if using setDest converts e4 to (5,5).
    public void testDestinationParsing() {
        Move move = new Move("e2");

        move.setDest("e4");

        assertEquals(5, move.nx);
        assertEquals(5, move.ny);

    }
}