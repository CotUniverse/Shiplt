import java.util.List;
import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
        private final double maxBoxWeight;
        private double currentBoxWeight;
        private final List<T> parcelBox = new ArrayList<>();

        public ParcelBox(double maxBoxWeight) {
            this.maxBoxWeight = maxBoxWeight;
        }

        public String addParcel(T newParcel) {
            currentBoxWeight += newParcel.getWeight();
            if (currentBoxWeight <= maxBoxWeight) {
                parcelBox.add(newParcel);
                return "Посылка добавлена в коробку";
            } else {
                return "Посылку добавить нельзя. Коробка переполнена.";
            }
        }

        public void getAllParcels() {
            for(T parcel : parcelBox) {
                System.out.println(parcel.getDescription());
            }
        }

}
