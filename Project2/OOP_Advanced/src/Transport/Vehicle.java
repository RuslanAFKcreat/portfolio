package Transport;

public abstract class Vehicle {
    String model;
    int speed;
    int x;
    boolean isMoving;
    public Vehicle(String model, int speed) {
        this.model = model;
        this.speed = speed;
        this.x = 0;
        this.isMoving = true;
    }
    public void move(){
        if(isMoving) {
            this.x += speed;
            System.out.println("Транспорт "+ model+" проехал "+ speed +"км. В общем он проехал "+x+ "км." );
        }else {
            System.out.println(model + " не может больше ехать! ");
        }
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return model + " (скорость: " + speed + " км/ч, позиция: " + x + " км)";
    }
}
