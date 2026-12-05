package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

public class PerishableParcelTest {

    @Test
    public void shouldNotBeExpiredBeforeTimeToLiveEnds() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Москва", 10, 5);
        Assertions.assertFalse(parcel.isExpired(12));
    }

    @Test
    public void shouldBeExpiredAfterTimeToLiveEnds() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Москва", 10, 5);
        Assertions.assertTrue(parcel.isExpired(20));
    }

    @Test
    public void shouldNotBeExpiredOnLastDayOfTimeToLive() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Москва", 10, 5);
        Assertions.assertFalse(parcel.isExpired(15));
    }

    @Test
    public void shouldBeExpiredOnNextDayAfterTimeToLive() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 2, "Москва", 10, 5);
        Assertions.assertTrue(parcel.isExpired(16));
    }
}
