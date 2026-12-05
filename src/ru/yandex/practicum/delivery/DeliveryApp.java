package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(50);
    private static ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(70);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportTrackingStatus();
                    break;
                case 5:
                    showBoxContent();
                    break;
                case 0:
                    System.out.println("Программа завершена.");
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить местоположение отслеживаемых посылок");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки: 1 — стандартная, 2 — хрупкая, 3 — скоропортящаяся");
        int type = Integer.parseInt(scanner.nextLine());
        if (type < 1 || type > 3) {
            System.out.println("Неверный тип посылки.");
            return;
        }

        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();
        System.out.println("Введите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();
        System.out.println("Введите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        if (type == 1) {
            StandardParcel parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
            if (standardBox.addParcel(parcel)) {
                allParcels.add(parcel);
                System.out.println("Посылка добавлена.");
            }
        } else if (type == 2) {
            FragileParcel parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
            if (fragileBox.addParcel(parcel)) {
                allParcels.add(parcel);
                trackableParcels.add(parcel);
                System.out.println("Посылка добавлена.");
            }
        } else {
            System.out.println("Введите срок хранения в днях:");
            int timeToLive = Integer.parseInt(scanner.nextLine());
            PerishableParcel parcel = new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive);
            if (perishableBox.addParcel(parcel)) {
                allParcels.add(parcel);
                System.out.println("Посылка добавлена.");
            }
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void reportTrackingStatus() {
        if (trackableParcels.isEmpty()) {
            System.out.println("Нет посылок с трекингом.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContent() {
        System.out.println("Выберите коробку: 1 — стандартные, 2 — хрупкие, 3 — скоропортящиеся");
        int type = Integer.parseInt(scanner.nextLine());
        List<? extends Parcel> parcels;
        if (type == 1) {
            parcels = standardBox.getAllParcels();
        } else if (type == 2) {
            parcels = fragileBox.getAllParcels();
        } else if (type == 3) {
            parcels = perishableBox.getAllParcels();
        } else {
            System.out.println("Неверный тип коробки.");
            return;
        }

        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }
        for (Parcel parcel : parcels) {
            System.out.println(parcel.getDescription());
        }
    }

}
