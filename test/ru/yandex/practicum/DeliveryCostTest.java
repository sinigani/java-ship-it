package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

public class DeliveryCostTest {

    @Test
    public void shouldReturn20ForStandardParcelWithWeight10() {
        StandardParcel parcel = new StandardParcel("Книги", 10, "Москва", 1);
        Assertions.assertEquals(20, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldReturn40ForFragileParcelWithWeight10() {
        FragileParcel parcel = new FragileParcel("Ваза", 10, "Москва", 1);
        Assertions.assertEquals(40, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldReturn30ForPerishableParcelWithWeight10() {
        PerishableParcel parcel = new PerishableParcel("Пирог", 10, "Москва", 1, 3);
        Assertions.assertEquals(30, parcel.calculateDeliveryCost());
    }

    @Test
    public void shouldReturn0ForParcelWithWeight0() {
        StandardParcel parcel = new StandardParcel("Пустая коробка", 0, "Москва", 1);
        Assertions.assertEquals(0, parcel.calculateDeliveryCost());
    }
}
