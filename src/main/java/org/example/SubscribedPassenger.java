package org.example;

public class SubscribedPassenger extends Passenger {
    private double tripCost;
    public SubscribedPassenger(String name, int id) {
        super(name, id);
    }

    @Override
    public String reserve(Car resverdCar) throws Exception {
        if (super.getResverdCar()!=null)throw new Exception("Tha Passenger already have a reservation");
        if (resverdCar.getMaxNumOfPassengers()==0) throw new Exception("Tha car is full");
        super.setResverdCar(resverdCar);
        resverdCar.decreasingMaxNumOfPassengers();
        this.tripCost= resverdCar.getRoute().getTripPrice()-(resverdCar.getRoute().getTripPrice()*0.5);
        return "Trip is successfully reserved and it cost: "+this.tripCost;
    }

    @Override
    public String displayInfo() throws Exception {
        if (super.getResverdCar()==null)throw new Exception("Tha Passenger have no reservation");

        return "Passenger Name: " + super.getName() +
                "\nPassenger Id: " + super.getId() +
                "\nReserved Car Code: " + getResverdCar().getCode() +
                "\nReserved Car route cost: "+getResverdCar().getRoute().getTripPrice() +
                "\nPassenger is Subscribed!!"+
                "\nPassenger Get 50% off!!"+
                "\nThe Trip will cost: "+tripCost;
    }
}
