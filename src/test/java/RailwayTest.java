import org.junit.Test;
import static org.junit.Assert.*;

public class RailwayTest {

    @Test
    public void valid() {
        assertTrue(Railway.validRoute("Delhi", "Hyderabad"));
    }

    @Test
    public void invalid() {
        assertFalse(Railway.validRoute("Delhi", "Delhi"));
    }
}
