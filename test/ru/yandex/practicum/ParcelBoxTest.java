package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandardParcel;

public class ParcelBoxTest {

    @Test
    public void shouldAddParcelWhenWeightIsLessThanMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книги", 5, "Москва", 1));
        Assertions.assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelWhenWeightIsMoreThanMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книги", 5, "Москва", 1));
        box.addParcel(new StandardParcel("Одежда", 6, "Москва", 1));
        Assertions.assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelWhenWeightIsEqualToMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книги", 4, "Москва", 1));
        box.addParcel(new StandardParcel("Одежда", 6, "Москва", 1));
        Assertions.assertEquals(2, box.getAllParcels().size());
    }
}
