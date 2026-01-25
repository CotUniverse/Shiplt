public class StandartParcel extends Parcel {
    private static final int BASE_COST = 2;

    public StandartParcel(String description, double weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, BASE_COST);
    }
}
