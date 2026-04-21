import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class TestLion {
    @Mock
    Feline feline;

    @Test
    public void correctKittensCount() throws Exception {
        int expectedKittensCount = 2;
        Mockito.when(feline.getKittens()).thenReturn(expectedKittensCount);
        Lion lion = new Lion("Самка", feline);

        int actualKittensCount = lion.getKittens();

        assertEquals(expectedKittensCount, actualKittensCount);
        Mockito.verify(feline, Mockito.times(1)).getKittens();

    }
    @Test
    public void correctFoodListLion() throws Exception {
        List<String> expectedFoodLion = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(feline.getFood("Хищник")).thenReturn(expectedFoodLion);

        Lion lion = new Lion("Самец", feline);

        List<String> actualFood = lion.getFood();

        assertEquals(expectedFoodLion, actualFood);
        Mockito.verify(feline).getFood("Хищник");

    }
    @Test(expected = Exception.class)
    public void shouldThrowExceptionWhenInvalidSex() throws Exception {

        new Lion("Неизвестный пол", feline);
    }


}
