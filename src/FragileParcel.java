public class FragileParcel extends Parcel implements Trackable {
    private static final int BASE_COST = 4;

    public FragileParcel(String description, double weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, BASE_COST);
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка " + getDescription() + " изменила свое местоположение на " + newLocation);
    }

    @Override
    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " обёрнута в защитную плёнку");
        System.out.println("Посылка " + getDescription() + " упакована");
    }
}