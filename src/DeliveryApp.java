import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();
    static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>();
    static ParcelBox<StandartParcel> standartParcelBox = new ParcelBox<>();
    static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>();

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

            System.out.println("Введите месяц отправления посылки");
            int sendDay = Integer.parseInt(scanner.nextLine());

            printParcelTypes();
            int parcelType = Integer.parseInt(scanner.nextLine());

            if (parcelType == 1) {
                standartParcelBox.addParcel(new StandartParcel(description, weight, deliveryAddress, sendDay));
                allParcels.add(new StandartParcel(description, weight, deliveryAddress, sendDay));
            } else if (parcelType == 2) {
                if (fragileParcelBox.getCurrentBoxWeight() <= fragileParcelBox.getMaxBoxWeight()) {
                    fragileParcelBox.addParcel(new FragileParcel(description, weight, deliveryAddress, sendDay));
                    allParcels.add(new FragileParcel(description, weight, deliveryAddress, sendDay));
                    trackableParcels.add(new FragileParcel(description, weight, deliveryAddress, sendDay));
                    printStatus();
                } else {
                    System.out.println("Достигнут максимальный вес коробки!");
                }
            } else if (parcelType == 3) {
                System.out.println("Введите срок годности в днях");
                //сюда можно запихнуть проверку на срок годности в виде метода. Сам метод реалтзовать ниже
                int timeToLive = Integer.parseInt(scanner.nextLine());
                perishableParcelBox.addParcel(new PerishableParcel(description, weight, deliveryAddress, sendDay,
                        timeToLive));
                allParcels.add(new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive));
            } else {
                System.out.println("Введите указанные типы посылки");
            }
        } catch (Exception e) {
            System.out.println("Неверный ввод");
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
