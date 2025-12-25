import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineParameterizedTest {
    private final int expectedKittens;

    public FelineParameterizedTest(int expectedKittens) {
        this.expectedKittens = expectedKittens;
    }

    @Parameterized.Parameters(name = "Количество котят: {0}")
    public static Object[][] kittensAmount(){
        return new Object[][] {
                {1}, {3}, {5}, {10}, {0}
        };
    }

    @Test
    public void testGetKittensWithArgument() {
        Feline feline = new Feline();
        int kittens = feline.getKittens(expectedKittens);
        assertEquals(expectedKittens, kittens);
    }
}
