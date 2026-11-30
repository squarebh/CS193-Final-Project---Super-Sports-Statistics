import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SportTest {
    @Test
    void nhlAndWnbaHaveCorrectEspnPaths() {
        assertEquals("hockey", Sport.NHL.getSportPath());
        assertEquals("nhl", Sport.NHL.getLeaguePath());
        assertEquals("basketball", Sport.WNBA.getSportPath());
        assertEquals("wnba", Sport.WNBA.getLeaguePath());
    }
}