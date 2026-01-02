package ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
