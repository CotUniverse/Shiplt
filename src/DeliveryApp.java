import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableParcels = new ArrayList<>();
    static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(10);
    static ParcelBox<StandartParcel> standartParcelBox = new ParcelBox<>(10);
    static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(10);

    public static void main(String[] args) {

        boolean running = true;
        while (running) {
            showMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> addParcel();
                    case 2 -> sendParcels();
                    case 3 -> calculateCosts();
                    case 4 -> showBoxContents();
                    case 0 -> running = false;
                    default -> System.out.println("Неверный выбор.");
                }
            } catch (Exception e) {
                System.out.println("Неверный ввод");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        try {
            System.out.println("Введите описание посылки");
            String description = scanner.nextLine();

            System.out.println("Введите вес посылки (кг)");
            double weight = Double.parseDouble(scanner.nextLine());

            System.out.println("Введите адресс посылки");
            String deliveryAddress = scanner.nextLine();

            System.out.println("Введите номер дня отправления посылки");
            int sendDay = Integer.parseInt(scanner.nextLine());

            printParcelTypes();
            int parcelType = Integer.parseInt(scanner.nextLine());

            switch (parcelType) {
                case 1 ->
                        addParcelToLists(new StandartParcel(description, weight, deliveryAddress, sendDay), parcelType);
                case 2 ->
                        addParcelToLists(new FragileParcel(description, weight, deliveryAddress, sendDay), parcelType);
                case 3 -> sendParcelIfNotExpired(description, weight, deliveryAddress, sendDay, parcelType);
                default -> System.out.println("Введите указанные типы посылки");
            }
        } catch (Exception e) {
            System.out.println("Неверный ввод");
        }
    }

    private static void sendParcelIfNotExpired(String description, double weight, String deliveryAddress,
                                               int sendDay, int parcelType) {
        System.out.println("Введите срок годности в днях");
        int timeToLive = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите текущий день продукта");
        int currentDay = Integer.parseInt(scanner.nextLine());

        PerishableParcel parcel = new PerishableParcel(description, weight, deliveryAddress,
                sendDay, timeToLive);

        if (parcel.isExpired(currentDay)) {
            System.out.println("Поысылка не испортилась");
            addParcelToLists(parcel, parcelType);
        } else {
            System.out.println("Посылка испортилась");
        }
    }

    private static <T extends Parcel> void addParcelToLists(T parcel, int parcelType) {
        if (parcelType == 1) {
            standartParcelBox.addParcel((StandartParcel) parcel);
            allParcels.add(parcel);
        } else if (parcelType == 2) {
            fragileParcelBox.addParcel((FragileParcel) parcel);
            allParcels.add(parcel);
            trackableParcels.add((FragileParcel) parcel);
            printStatus();
        } else if (parcelType == 3) {
            perishableParcelBox.addParcel((PerishableParcel) parcel);
            allParcels.add(parcel);
        }
    }

    private static void printParcelTypes() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 - Обычная");
        System.out.println("2 - Хрупкая");
        System.out.println("3 - Скоропортящаяся");
    }

    private static int selectBoxType() {
        System.out.println("Выберите коробку:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Хрупкая");
        System.out.println("3 — Скоропортящаяся");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > 3) {
                System.out.println("Нет такой коробки.");
                return -1;
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Введите 1, 2 или 3.");
            return -1;
        }
    }

    private static void showBoxContents() {
        int boxType = selectBoxType();

        switch (boxType) {
            case 1 -> standartParcelBox.getAllParcels();
            case 2 -> fragileParcelBox.getAllParcels();
            case 3 -> perishableParcelBox.getAllParcels();
        }
    }

    private static void printStatus() {
        for (Trackable parcel : trackableParcels) {
            System.out.println("Ведите новое местоположение посылки:");
            String newLocation = scanner.nextLine();
            parcel.reportStatus(newLocation);
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        double allDeliveryCost = 0;
        for (Parcel parcel : allParcels) {
            allDeliveryCost += parcel.calculateDeliveryCost();
        }

        System.out.println(allDeliveryCost);
    }

}
