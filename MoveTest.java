import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MoveTest {

    @Test
    public void testValidMoveParsing() {
        // Δοκιμάζουμε αν μετατρέπει σωστά το "e2" σε συντεταγμένες
        Move move = new Move("e2");

        assertTrue(move.valid_format, "Το format 'e2' πρέπει να είναι έγκυρο");
        assertEquals(7, move.x, "Το '2' πρέπει να μετατραπεί στη γραμμή 7");
        assertEquals(5, move.y, "Το 'e' πρέπει να μετατραπεί στη στήλη 5");
    }

    @Test
    public void testInvalidMoveParsing() {
        // Δοκιμάζουμε ένα λάθος input
        Move move = new Move("z9");

        assertFalse(move.valid_format, "Το format 'z9' ΔΕΝ πρέπει να είναι έγκυρο");
    }

    @Test
    public void testDestinationParsing() {
        // 1. Φτιάχνουμε ένα νέο αντικείμενο Move (π.χ. το πιόνι ξεκινάει από το "e2")
        Move move = new Move("e2");

        // 2. Βάλε το πιόνι να έχει προορισμό το "e4" καλώντας τη μέθοδο setDest.
        // --- ΓΡΑΨΕ ΤΟΝ ΚΩΔΙΚΑ ΣΟΥ ΕΔΩ ---


        // 3. Γράψε δύο assertEquals για να ελέγξεις αν τα nx και ny υπολογίστηκαν σωστά!
        // Hint: Το "e4" μεταφράζεται σε nx = 5 και ny = 5.
        // --- ΓΡΑΨΕ ΤΟΝ ΚΩΔΙΚΑ ΣΟΥ ΕΔΩ ---
        //

    }
}