import com.example.Cat;
import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class TestCat {
    @Mock
    Feline feline;

    @Test
    public void correctSoundCat() {
        Cat cat = new Cat(feline);
        String expectedSoundCat = "Мяу";

        String actualSoundCat = cat.getSound();
        assertEquals(expectedSoundCat, actualSoundCat);
    }

    @Test
    public void correctFoodListCat() throws Exception {
        Cat cat = new Cat(feline);
        List<String> expectedFoodCat = List.of("Мясо", "Рыба");

        Mockito.when(feline.eatMeat()).thenReturn(expectedFoodCat);

        List<String> actualFoodCat = cat.getFood();

        assertEquals(expectedFoodCat, actualFoodCat);
    }
}
