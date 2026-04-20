package org.example;

public class NonSubscribedPassenger extends Passenger{
    private boolean haveCupon;
    private double tripCost;

    public NonSubscribedPassenger(String name, int id, boolean haveCupon) {
        super(name, id);
        this.haveCupon = haveCupon;
    }

    @Override
    public String reserve(Car resverdCar) throws Exception {
        if (super.getResverdCar()!=null)throw new Exception("Tha Passenger already have a reservation");
        if (resverdCar.getMaxNumOfPassengers()==0) throw new Exception("Tha car is full");
        super.setResverdCar(resverdCar);
        resverdCar.decreasingMaxNumOfPassengers();
        if (haveCupon){
        this.tripCost= resverdCar.getRoute().getTripPrice()-(resverdCar.getRoute().getTripPrice()*0.1);
        }else this.tripCost= resverdCar.getRoute().getTripPrice();
        return "Trip is successfully reserved and it cost: "+this.tripCost;
    }

    @Override
    public String displayInfo() throws Exception {
        if (super.getResverdCar()==null)throw new Exception("Tha Passenger have no reservation");

        return "Passenger Name: " + super.getName() +
                "\nPassenger Id: " + super.getId() +
                "\nReserved Car Code: " + getResverdCar().getCode() +
                "\nReserved Car route cost: "+getResverdCar().getRoute().getTripPrice() +
                "\nPassenger is Not Subscribed!!"+
                ((haveCupon)?"\nPassenger have Cupon and Gets 10% off!!":"\nPassenger have no Cupon!!")+
                "\nThe Trip will cost: "+tripCost;
    }
}
