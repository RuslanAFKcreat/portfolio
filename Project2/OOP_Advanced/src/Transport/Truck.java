package Transport;

import interfaces.Breakable;
import interfaces.CargoCapable;
import interfaces.Refuelled;

public class Truck extends Vehicle implements Breakable, Refuelled, CargoCapable{
    private int fuel;
    private int x;
    private boolean broken;
    private boolean cargo;
    int consumption = fuel - 7;
    public Truck(String model, int speed) {
        super(model, speed);
        fuel = 200;
        broken = false;
        cargo = false;

    }

    @Override
    public void move() {
        if(fuel<0){
            System.out.println("Машина "+ model + " сломана!");
            refuel();
            return;
        }
        if(broken){
            System.out.println("Машина "+ model + " сломана!");
            repair();
        }
        System.out.print(model + " движется со скоростью " + speed + " км/ч");
        this.x += speed;
        System.out.println(" (топливо: " + fuel + ", позиция: " + x + ")");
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
    public boolean cargo() {
        cargo = !cargo;  // инвертируем значение
        if (cargo) {
            System.out.println(model + " загружен грузом!");
            cargoSpeed();
        } else {
            System.out.println(model + " разгружен!");
            speed = speed * 2;  // возвращаем скорость
        }
        return cargo;

    }

    @Override
    public void cargoSpeed() {
        System.out.println("Из за груза скорость снизилась в 2 раза!");
        speed = speed/2;
    }

    @Override
    public void refuel() {
        if(!broken) {
            fuel = 200;
            System.out.println(model + " заправлена! Текущее топливо: " + fuel);
        }else{
            System.out.println("Нужен ремонт");
        }
    }
}
