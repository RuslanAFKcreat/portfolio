package Transport;

import interfaces.Accelerateable;
import interfaces.Breakable;

public class Bicycle extends Vehicle implements Breakable, Accelerateable {
    private boolean broken;
    private int accelerateBonus;
    private int x;
    public Bicycle(String model, int speed) {
        super(model, speed);
        broken = false;
        accelerateBonus = 0;
    }

    @Override
    public void move() {
        if(broken){
            System.out.println(model+" сломался! Нужен ремонт");
            repair();
        }
        int currentMove = speed+accelerateBonus;
        this.x += currentMove;
        System.out.println(model + " движется со скоростью " + currentMove + " км/ч (Позиция: "+ x+")");
    }

    @Override
    public void acceleration() {
        accelerateBonus = 10;
        System.out.println(model+ " ускорился на 10км/ч.");
    }

    @Override
    public boolean isBroked() {
        if(Math.random()>0.2){
            broken = false;
        }
        return broken;
    }

    @Override
    public void repair() {
        broken = false;
        System.out.println(model+" отремонтирован");
    }
}
