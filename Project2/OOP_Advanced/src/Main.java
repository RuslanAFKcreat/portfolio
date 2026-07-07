import Transport.*;

import interfaces.*;

public class Main {
    public static void main(String[] args) {
        Car car = new Car("Tesla", 100);
        Bicycle bike = new Bicycle("BMX", 25);
        Truck truck = new Truck("Volvo", 70);
        truck.cargo();
        car.acceleration();
        Competition competition = new Competition(1000);
        Vehicle[] vehicles = {car, bike, truck};
        Vehicle winner = competition.race(vehicles);
        System.out.println("Победил: " + winner);
    }
}