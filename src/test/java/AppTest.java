import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testCircle() {
        assertEquals(78.5, App.areaCircle(5), 0.001);
    }

    @Test
    public void testSquare() {
        assertEquals(16.0, App.areaSquare(4), 0.001);
    }
}