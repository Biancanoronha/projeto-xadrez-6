import static org.junit.Assert.*;
import org.junit.Test;

public class TabuleiroTest {

    @Test
    public void testeCasaLivre() {
        Tabuleiro t = new Tabuleiro();

        assertTrue(t.casaLivre("a3"));

        assertTrue(t.casaLivre("a8") == false);
    }
}