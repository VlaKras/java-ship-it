import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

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
        assertFalse(boxForStandartParcels.parcelBox.isEmpty());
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
        assertTrue(boxForStandartParcels.parcelBox.isEmpty());
    }
}
