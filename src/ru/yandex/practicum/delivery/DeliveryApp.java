package ru.yandex.practicum.delivery;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<FragileParcel> trackableParcels = new ArrayList<>();
    private static ParcelBox<StandartParcel> boxForStandartParcels = new ParcelBox<>(15);
    private static ParcelBox<FragileParcel> boxForFragileParcels = new ParcelBox<>(10);
    private static ParcelBox<PerishableParcel> boxForPerishableParcels = new ParcelBox<>(8);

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
                    requestStatus();
                    break;
                case 5:
                    showBox();
                    break;
                case 0:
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
        System.out.println("4 — Отследить хрупкую посылку");
        System.out.println("5 - Показать содержимое коробки");
        System.out.println("0 — Завершить");

    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Что вы хотите отправить?");
        String description = scanner.nextLine();
        System.out.println("Сколько килограмм весит ваша посылка?");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите адрес доставки");
        String deliveryAddress = scanner.nextLine();
        System.out.println("Укажите дату отправки");
        int sendDay = Integer.parseInt(scanner.nextLine());

        System.out.println("Выберите тип посылки:");
        System.out.println("1 - Стандартная посылка");
        System.out.println("2 - Хрупкая посылка");
        System.out.println("3 - Скоропортящаяся посылка");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                StandartParcel standartParcel = new StandartParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(standartParcel);
                boxForStandartParcels.addParcel(standartParcel);
                break;
            case 2:
                FragileParcel fragileParcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                allParcels.add(fragileParcel);
                boxForFragileParcels.addParcel(fragileParcel);
                trackableParcels.add(fragileParcel);
                break;
            case 3:
                System.out.println("Укажите срок годности посылки");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel perishableParcel = new PerishableParcel(
                        description,
                        weight,
                        deliveryAddress,
                        sendDay,
                        timeToLive
                );
                allParcels.add(perishableParcel);
                boxForPerishableParcels.addParcel(perishableParcel);
                break;
            default:
                System.out.println("Неверный выбор.");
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
        int deliveryCostsSum = 0;
        for (Parcel parcel : allParcels) {
            deliveryCostsSum += parcel.calculateDeliveryCost(parcel.getBasicCost());
        }
        System.out.println(deliveryCostsSum);
    }

    private static void requestStatus() {
        if (!trackableParcels.isEmpty()) {
            System.out.println("Укажите локацию");
            String newLocation = scanner.nextLine();
            for (FragileParcel fragileParcel : trackableParcels) {
                fragileParcel.reportStatus(newLocation);
            }
        } else {
            System.out.println("Список хрупких посылок пуст");
        }
    }

    private static void showBox() {
        System.out.println("Выберите коробку с посылками");
        System.out.println("1 - Коробка с стандартными посылками");
        System.out.println("2 - Коробка с хрупкими посылками");
        System.out.println("3 - Коробка с скоропортящимися посылками");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                if (!boxForStandartParcels.parcelBox.isEmpty()) {
                    boxForStandartParcels.getAllParcels();
                } else {
                    System.out.println("Коробка пустая");
                }
                break;
            case 2:
                if (!boxForFragileParcels.parcelBox.isEmpty()) {
                    boxForFragileParcels.getAllParcels();
                } else {
                    System.out.println("Коробка пустая");
                }
                break;
            case 3:
                if (!boxForPerishableParcels.parcelBox.isEmpty()) {
                    boxForPerishableParcels.getAllParcels();
                } else {
                    System.out.println("Коробка пустая");
                }
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

}
