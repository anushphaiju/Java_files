interface Drivable {

    void start();

    void accelerate();

    void brake();
}

class Task12Car implements Drivable {

    @Override
    public void start() {
        System.out.println("Car is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Car is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Car is braking");
    }
}

class Task12Truck implements Drivable {

    @Override
    public void start() {
        System.out.println("Truck is starting");
    }

    @Override
    public void accelerate() {
        System.out.println("Truck is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Truck is braking");
    }
}

public class Task12 {

    public static void main(String[] args) {

        Task12Car c = new Task12Car();
        Task12Truck t = new Task12Truck();

        System.out.println("Car:");
        c.start();
        c.accelerate();
        c.brake();

        System.out.println("\nTruck:");
        t.start();
        t.accelerate();
        t.brake();
    }
}