package ru.yandex.practicum.delivery;

public class Parcel {
    //добавьте реализацию и другие необходимые классы
    protected String description;
    protected int weight;
    protected String deliveryAddress;
    protected int sendDay;
    private static int basicCost = 0;

    Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    public  int getWeight() {
        return weight;
    }

    public int getBasicCost() {
        return basicCost;
    }

    public void packageItem() {
        System.out.println("Посылка " + description + " упакована.");
    }

    public void deliver() {
        System.out.println("Посылка " + description + " доставлена по адресу " + deliveryAddress);
    }

    public int calculateDeliveryCost(int basicCost) {
        return weight * basicCost;
    }

    @Override
    public String toString() {
        return description;
    }
}
