package ru.yandex.practicum.delivery;

import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
    private int maxWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public ArrayList<T> parcelBox = new ArrayList<>();

    public void addParcel(T parcel) {
        maxWeight -= parcel.getWeight();
        if (maxWeight >= 0) {
            parcelBox.add(parcel);
        } else {
            System.out.println("Коробка переполнена");
        }
    }

    public void getAllParcels() {
        for(T parcel : parcelBox) {
            System.out.println(parcel);
        }
    }

}
