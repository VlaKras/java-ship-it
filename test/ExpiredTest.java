import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ExpiredTest {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Скоропортящаяся посылка",
                3,
                "Адрес",
                2,
                3
        );

    @Test
    public void shouldBeTrue() {
        boolean value = perishableParcel.isExpired(6);
        assertTrue(value);
    }

    @Test
    public void shouldBeFalse() {
        boolean value = perishableParcel.isExpired(5);
        assertFalse(value);
    }

}
