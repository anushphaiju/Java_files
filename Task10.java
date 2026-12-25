abstract class Vehicle {

    abstract double fuelEfficiency();

    abstract int topSpeed();
}

class Task10Car extends Vehicle {
    double distance;
    double fuel;

    Task10Car(double distance, double fuel) {
        this.distance = distance;
        this.fuel = fuel;
    }

    @Override
    double fuelEfficiency() {
        return distance / fuel;
    }

    @Override
    int topSpeed() {
        return 180;
    }
}

class Task10Bike extends Vehicle {
    double distance;
    double fuel;

    Task10Bike(double distance, double fuel) {
        this.distance = distance;
        this.fuel = fuel;
    }

    @Override
    double fuelEfficiency() {
        return distance / fuel;
    }

    @Override
    int topSpeed() {
        return 120;
    }
}

public class Task10 {
    public static void main(String[] args) {

        Task10Car c = new Task10Car(500, 25);
        Task10Bike b = new Task10Bike(300, 10);

        System.out.println("Car Details:");
        System.out.println("Fuel Efficiency: "
                + c.fuelEfficiency() + " km/l");
        System.out.println("Top Speed: "
                + c.topSpeed() + " km/h");

        System.out.println("\nBike Details:");
        System.out.println("Fuel Efficiency: "
                + b.fuelEfficiency() + " km/l");
        System.out.println("Top Speed: "
                + b.topSpeed() + " km/h");
    }
}