import java.util.Objects;

class Vehicle {
    protected String brand;

    public Vehicle(String brand) {
        this.brand = brand;
    }

    protected String getSpecs() {
        return "Brand: " + brand;
    }
}

class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Doors: " + numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        Car car = (Car) o;
        return numDoors == car.numDoors && Objects.equals(brand, car.brand);
    }
}

class Bicycle extends Vehicle {
    private boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand);
        this.hasBasket = hasBasket;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Has Basket: " + hasBasket;
    }
}

public class Sheet9Q1 {
    public static void inspectVehicle(Vehicle v) {
        if (v == null) {
            System.out.println("Unknown vehicle type");
            return;
        }
        System.out.println(v.getSpecs());
        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println("Car doors: " + c.getNumDoors());
        } else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println("Bicycle basket: " + b.isHasBasket());
        } else {
            System.out.println("Unknown vehicle type");
        }
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 4);
        Car c2 = new Car("Toyota", 4);
        Bicycle b1 = new Bicycle("Trek", true);

        inspectVehicle(c1);
        inspectVehicle(b1);
        inspectVehicle(new Vehicle("Generic"));

        System.out.println("c1 == c2: " + (c1 == c2));
        System.out.println("c1.equals(c2): " + c1.equals(c2));
    }
}