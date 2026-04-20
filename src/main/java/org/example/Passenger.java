package org.example;

public abstract class Passenger {
    private String name;
    private int id;
    private Car resverdCar;

    public Passenger(String name, int id) {
        this.name = name;
        this.id = id;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Car getResverdCar() {
        return resverdCar;
    }

    public void setResverdCar(Car resverdCar) {
        this.resverdCar = resverdCar;
    }
    public abstract String reserve(Car resverdCar) throws Exception;
    public abstract String displayInfo() throws Exception;


}
