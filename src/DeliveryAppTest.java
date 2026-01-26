import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class DeliveryAppTest{
    Parcel parcel = new FragileParcel("Стаканы", 10, "ул. Покрышкина", 10);
    PerishableParcel perishableParcel = new PerishableParcel("Ягоды", 5, "ул. Покрышкина", 5, 10);
    ParcelBox<StandartParcel> standartParcelBox= new ParcelBox<>(10);
    @Test
    public void shouldBeEquals() {
        assertEquals(40, parcel.calculateDeliveryCost(), 0);
    }

    @Test
    public void shouldBeNotEquals() {
        assertNotEquals(20, parcel.calculateDeliveryCost(), 0);
    }

    @Test
    public void shouldBeFalseWhenCurrentDayIs16() {
        assertFalse(perishableParcel.isExpired(16));
    }

    @Test
    public void shouldBeTrueWhenCurrentDayIs6() {
        assertTrue(perishableParcel.isExpired(6));
    }

    @Test
    public void shouldBeTrueWhenCurrentDayIs10() {
        assertTrue(perishableParcel.isExpired(10));
    }

    @Test
    public void shouldBeAddedIfWeightIs9() {
        StandartParcel standartParcel = new StandartParcel("Игрушки", 9, "ул. Покрышкина", 10);
        assertEquals("Посылка добавлена в коробку",standartParcelBox.addParcel(standartParcel));
    }

    @Test
    public void shouldBeAddedIfWeightIs4() {
        StandartParcel standartParcel = new StandartParcel("Игрушки", 4, "ул. Покрышкина", 10);
        assertEquals("Посылка добавлена в коробку",standartParcelBox.addParcel(standartParcel));
    }

    @Test
    public void shouldBeAddedIfWeightIsMoreThanMaxBoxWeight() {
        StandartParcel standartParcel = new StandartParcel("Игрушки", 11, "ул. Покрышкина", 10);
        assertEquals("Посылку добавить нельзя. Коробка переполнена.",standartParcelBox.addParcel(standartParcel));
    }
}
