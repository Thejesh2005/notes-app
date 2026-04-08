import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class NotesAppTest {

    @Test
    void testAddition() {
        assertEquals(5, NotesApp.add(2, 3));
    }
}