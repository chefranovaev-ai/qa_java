import com.example.Feline;
import com.example.LionAlex;
import org.junit.Before;
import org.junit.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;

public class TestLionAlex {

    Feline feline;
    LionAlex lionAlex;

    @Before
    public void setUp() throws Exception {
        lionAlex = new LionAlex(feline);
    }

    @Test
    public void correctFriends() throws Exception {

        List<String> expectedFriends = List.of("Зебра Марти", "Бегемотиха Глория", "Жираф Мелман");
        List<String> actualFriends = lionAlex.getFriends();

        assertEquals(expectedFriends, actualFriends);
    }

    @Test
    public void correctPlaceOfLiving() throws Exception {

        String expectedPlaceOfLiving = "Нью-Йоркский зоопарк";
        String actualPlaceOfLiving = lionAlex.getPlaceOfLiving();

        assertEquals(expectedPlaceOfLiving, actualPlaceOfLiving);
    }

    @Test
    public void correctKittens() throws Exception {

        int expectedKittens = 0;
        int actualKittens = lionAlex.getKittens();

        assertEquals(expectedKittens, actualKittens);

    }
}
