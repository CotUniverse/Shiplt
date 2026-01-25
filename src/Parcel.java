public abstract class Parcel {
    private final String description;
    private final double weight;
    private final String deliveryAddress;
    private final int sendDay;
    private final int baseCost;

    public Parcel(String description, double weight, String deliveryAddress, int sendDay, int baseCost) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.baseCost = baseCost;
    }


    public String getDescription() {
        return description;
    }


    public double getWeight() {
        return weight;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }

    public void packageItem() {
        System.out.println("Посылка " + description + " упакована");
    }

    public void deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    public double calculateDeliveryCost() {
        return weight * baseCost;
    }

}
