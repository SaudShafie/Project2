package org.example;

public class Car {
    private String code;
    private Route route;
    private int maxNumOfPassengers;

    public Car(String code, Route route, int maxNumOfPassengers) {
        this.code = code;
        this.route = route;
        this.maxNumOfPassengers = maxNumOfPassengers;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public int getMaxNumOfPassengers() {
        return maxNumOfPassengers;
    }

    public void setMaxNumOfPassengers(int maxNumOfPassengers) {
        this.maxNumOfPassengers = maxNumOfPassengers;
    }
    public void decreasingMaxNumOfPassengers(){
        this.maxNumOfPassengers--;

    }
}
