package yeamin.sarder.smileyclock;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class ExampleUnitTest {
    @Test
    public void addition_isCorrect() {
        assertEquals(4, 2 + 2);
    }
    @Test
    public void smiley_test() {
        assertEquals("=|", Smiley.from180(0));
        assertEquals("=)", Smiley.from180(1));
        assertEquals("=(", Smiley.from180(2));
        assertEquals("=')", Smiley.from180(3));
        assertEquals("='(", Smiley.from180(4));
        assertEquals("=P", Smiley.from180(5));
        assertEquals("=D", Smiley.from180(6));
        assertEquals("=O", Smiley.from180(7));
        assertEquals("=*", Smiley.from180(8));
        assertEquals("=/", Smiley.from180(9));
        assertEquals(":|", Smiley.from180(10));
        assertEquals(";|", Smiley.from180(20));
        assertEquals("X|", Smiley.from180(30));
        assertEquals("#|", Smiley.from180(40));
        assertEquals("%|", Smiley.from180(50));
        assertEquals(">=|", Smiley.from180(60));
        assertEquals(">:|", Smiley.from180(70));
        assertEquals(">;|", Smiley.from180(80));
        assertEquals(">X|", Smiley.from180(90));
        assertEquals(">#|", Smiley.from180(100));
        assertEquals(">%|", Smiley.from180(110));
        assertEquals("O=|", Smiley.from180(120));
        assertEquals("O%/", Smiley.from180(179));




    }
}