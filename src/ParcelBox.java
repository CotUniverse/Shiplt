import java.util.List;
import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
        private static final int MAX_BOX_WEIGHT = 10;
        private int currentBoxWeight = 0;
        private List<T> parcelBox = new ArrayList<>();

        public ParcelBox() {
            currentBoxWeight++;
        }

        public void addParcel(T newParcel) {
            if (currentBoxWeight <= MAX_BOX_WEIGHT) {
                parcelBox.add(newParcel);
            } else {
                System.out.println("Превышен лимит коробки.");
            }
        }

        public void getAllParcels() {
            for(T parcel : parcelBox) {
                System.out.println(parcel.getDescription());
            }
        }

        public int getMaxBoxWeight() {
            return MAX_BOX_WEIGHT;
        }

        public int getCurrentBoxWeight() {
            return currentBoxWeight;
        }
}
