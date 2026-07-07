import Transport.Vehicle;

public class Competition {
    private int distance;
    public Competition(int distance){
        this.distance = distance;
        System.out.println("Дистанция: " + distance);

    }
    public Vehicle race(Vehicle[] vehicles) {
        int step = 0;

        while (true) {
            step++;
            System.out.println("\n--- Шаг " + step + " ---");

            for (Vehicle v : vehicles) {
                v.move();

                if (v.getX() >= distance) {
                    System.out.println("ПОБЕДИТЕЛЬ: " + v.getModel());
                    return v;
                }
            }

            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}


