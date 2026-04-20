package org.example;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Route route1 = new Route("Jeddah al-blad", "Tuwaiq Academic Riyadh", 600);
        Route route2 = new Route("Tuwaiq Academic Riyadh", "Jeddah al-blad", 800);
        Car car1 = new Car("LED-4424", route1, 2);
        Car car2 = new Car("ELD-4444", route2, 4);
        ArrayList<Passenger> passengers = new ArrayList<>();
        SubscribedPassenger passenger1 = new SubscribedPassenger("Saud", 111);
        SubscribedPassenger passenger2 = new SubscribedPassenger("Khalid", 112);
        NonSubscribedPassenger passenger3 = new NonSubscribedPassenger("Ammar", 115, true);
        NonSubscribedPassenger passenger4 = new NonSubscribedPassenger("Muhammed", 116, false);
        passengers.add(passenger1);
        passengers.add(passenger2);
        passengers.add(passenger3);
        passengers.add(passenger4);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////
        //Testing
        try {

            //--Testing if the passenger have no reservation
            //passengers.get(0).displayInfo();
            //--Assigning Subscribed passengers to car
            passengers.get(0).reserve(car1);
            System.out.println(passengers.get(0).displayInfo());
            ;
            passengers.get(1).reserve(car1);
            System.out.println(passengers.get(1).displayInfo());
            ;
            //--Testing if car gets full
            // passengers.get(2).reserve(car1);
            //--Testing Assigning Non Subscribed Passenger-Have cupon and don't
            passengers.get(2).reserve(car2);
            System.out.println(passengers.get(2).displayInfo());
            passengers.get(3).reserve(car2);
            System.out.println(passengers.get(3).displayInfo());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }
}