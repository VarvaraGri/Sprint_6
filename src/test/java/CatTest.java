import com.example.Cat;
import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.times;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {
    @Mock
    private Feline mockFeline;

    @Test
    public void testGetSoundReturnsMeow() {
        Cat cat = new Cat(mockFeline);
        String sound = cat.getSound();
        assertEquals("Мяу", sound);
    }

    @Test
    public void testGetFoodCallsEatMeat() throws Exception {
        Cat cat = new Cat(mockFeline);
        cat.getFood();
        Mockito.verify(mockFeline, times(1)).eatMeat();
    }

    @Test
    public void testGetFoodReturnPredatorFood() throws Exception {
        Cat cat = new Cat(mockFeline);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        Mockito.when(mockFeline.eatMeat()).thenReturn(expectedFood);
        List<String> food = cat.getFood();
        assertEquals(expectedFood, food);
    }

    @Test(expected = Exception.class)
    public void testGetFoodPropagatesException() throws Exception {
        Cat cat = new Cat(mockFeline);
        Mockito.when(mockFeline.eatMeat()).thenThrow(new Exception("Ошибка"));
        cat.getFood();
    }
}
