package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandartParcel;

public class ParcelBoxTest {
    ParcelBox<StandartParcel> boxForStandartParcels;

    @BeforeEach
    public void beforeEach() {
        boxForStandartParcels = new ParcelBox<>(10);
    }

    @Test
    public void shouldAddParcelToBox() {
        StandartParcel parcel = new StandartParcel(
                "Стандартная посылка",
                10,
                "Адрес",
                2
        );
        boxForStandartParcels.addParcel(parcel);
        Assertions.assertFalse(boxForStandartParcels.parcelBox.isEmpty());
    }

    @Test
    public void shouldNotAddParcelTiBox() {
        StandartParcel parcel = new StandartParcel(
                "Стандартная посылка",
                11,
                "Адрес",
                2
        );
        boxForStandartParcels.addParcel(parcel);
        Assertions.assertTrue(boxForStandartParcels.parcelBox.isEmpty());
    }
}
