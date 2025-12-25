import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {
    @Mock
    private Feline mockFeline;

    @Test
    public void testMaleLionHasMane() throws Exception {
        Lion lion = new Lion("Самец", mockFeline);
        assertTrue(lion.doesHaveMane());
    }

    @Test
    public void testFemaleLionDoesNotHaveMane() throws Exception {
        Lion lion = new Lion("Самка", mockFeline);
        assertFalse(lion.doesHaveMane());
    }

    @Test(expected = Exception.class)
    public void testInvalidSexThrowsException() throws Exception {
        new Lion("Неизвестный", mockFeline);
    }

    @Test
    public void testGetKittensCallsFelineGetKittens() throws Exception {
        Lion lion = new Lion("Самец", mockFeline);
        lion.getKittens();
        Mockito.verify(mockFeline, times(1)).getKittens();
    }

    @Test
    public void testGetKittensReturnsCorrectValue() throws Exception {
        Lion lion = new Lion("Самка", mockFeline);
        Mockito.when(mockFeline.getKittens()).thenReturn(3);
        int kittens = lion.getKittens();
        assertEquals(3, kittens);
    }

    @Test
    public void testGetFoodCallsFelineGetFood() throws Exception {
        Lion lion = new Lion("Самка", mockFeline);
        lion.getFood();
        Mockito.verify(mockFeline).getFood(anyString());
    }

    @Test
    public void testGetFoodReturnsCorrectFoodList() throws Exception {
        Lion lion = new Lion("Самка", mockFeline);
        List<String> expectedFood = Arrays.asList("Мясо", "Рыба", "Птица");
        Mockito.when(mockFeline.getFood("Хищник")).thenReturn(expectedFood);
        List<String> actualFood = lion.getFood();
        assertEquals(expectedFood, actualFood);
    }

    @Test(expected = Exception.class)
    public void testGetFoodPropagatesException() throws Exception {
        Lion lion = new Lion("Самец", mockFeline);
        Mockito.when(mockFeline.getFood("Хищник")).thenThrow(new Exception("Ошибка"));
        lion.getFood();
    }
}
