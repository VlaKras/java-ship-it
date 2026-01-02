package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandartParcel;

public class DeliveryCostTest {

    @Test
    public void standartParcelDeliveryCost() {
        StandartParcel standartParcel = new StandartParcel(
                "Стандартная посылка",
                3,
                "Адрес",
                2
        );
        int standartParcelCost = standartParcel.calculateDeliveryCost(standartParcel.getBasicCost());
        Assertions.assertEquals(6, standartParcelCost);
    }

    @Test
    public void fragileParcelDeliveryCost() {
        FragileParcel fragileParcel = new FragileParcel(
                "Хрупкая посылка",
                4,
                "Адрес",
                2
        );
        int fragileParcelCost = fragileParcel.calculateDeliveryCost(fragileParcel.getBasicCost());
        Assertions.assertEquals(12, fragileParcelCost);
    }

    @Test
    public void perishableParcelDeliveryCost() {
        PerishableParcel perishableParcel = new PerishableParcel(
                "Скоропортящаяся посылка",
                5,
                "Адрес",
                2,
                3
        );
        int perishableParcelCost = perishableParcel.calculateDeliveryCost(perishableParcel.getBasicCost());
        Assertions.assertEquals(20, perishableParcelCost);
    }
}