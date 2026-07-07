package Transport;

import interfaces.Accelerateable;
import interfaces.Breakable;
import interfaces.Refuelled;

public class Car extends Vehicle implements Refuelled, Breakable, Accelerateable {
    private int fuel;
    private boolean broken;
    private int accelerateBonus;
    public Car(String model,int speed){
        super(model,speed);
        this.fuel = 100;
        this.broken = false;
        accelerateBonus = 0;
    }

    @Override
    public void move() {
        if (this.fuel <= 0) {
            refuel();
            return;
        }
        if(broken){
            System.out.println("Машина "+ model + " сломана!");
            repair();
        }
        int currentSpeed = accelerateBonus + speed;
        System.out.print(model + " движется со скоростью " + currentSpeed + " км/ч");
        this.x += currentSpeed;
        fuel -= 5;
        System.out.println(" (топливо: " + fuel + ", позиция: " + x + ")");
    }

    @Override
    public void acceleration() {
        accelerateBonus = 20;
    }

    @Override
    public boolean isBroked() {
        if(Math.random()>0.2 && !broken){
            broken = true;
            System.out.println(model + " сломалась!");
        }
        return broken;
    }

    @Override
    public void repair() {
        broken = false;
        System.out.println(model + " отремонтирована!");
    }

    @Override
    public void refuel() {
        if(!broken) {
            fuel = 100;
            System.out.println(model + " заправлена! Текущее топливо: " + fuel);
        }else{
            System.out.println("Нужен ремонт");
        }
    }
}
