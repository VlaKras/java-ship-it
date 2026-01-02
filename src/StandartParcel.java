public class StandartParcel extends Parcel {

    StandartParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    @Override
    public int getBasicCost() {
        return 2;
    }
}
