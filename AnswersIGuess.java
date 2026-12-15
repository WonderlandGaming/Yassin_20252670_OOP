package oob.project.on.pkg14.december;

import java.util.ArrayList;
import java.util.Scanner;

interface Rentable {
    double calculateRent(int days);
}

abstract class Vehicle implements Rentable {
    String plate;
    String model;
    double dailyRate;

    Vehicle(String plate, String model, double dailyRate) {
        this.plate = plate;
        this.model = model;
        this.dailyRate = dailyRate;
    }

    abstract void showInfo();

    public double calculateRent(int days) {
        return dailyRate * days;
    }
}

class Car extends Vehicle {
    int seats;

    Car(String plate, String model, double dailyRate, int seats) {
        super(plate, model, dailyRate);
        this.seats = seats;
    }

    @Override
    void showInfo() {
        System.out.println("Car | " + model + " | " + plate + " | " + seats + " seats | " + dailyRate + " EGP/day");
    }

    @Override
    public double calculateRent(int days) {
        double total = super.calculateRent(days);
        if (days >= 7) {
            total = total * 0.9;
        }
        return total;
    }
}

class Bike extends Vehicle {
    Bike(String plate, String model, double dailyRate) {
        super(plate, model, dailyRate);
    }

    @Override
    void showInfo() {
        System.out.println("Bike | " + model + " | " + plate + " | " + dailyRate + " EGP/day");
    }

    @Override
    public double calculateRent(int days) {
        return super.calculateRent(days) + 50;
    }
}

class Bus extends Vehicle {
    int capacity;

    Bus(String plate, String model, double dailyRate, int capacity) {
        super(plate, model, dailyRate);
        this.capacity = capacity;
    }

    @Override
    void showInfo() {
        System.out.println("Bus | " + model + " | " + plate + " | " + capacity + " seats | " + dailyRate + " EGP/day");
    }

    @Override
    public double calculateRent(int days) {
        return super.calculateRent(days) + (200 * days);
    }
}

class Customer {
    int id;
    String name;
    String phone;

    Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }
}

public class AnswersIGuess {

    public static void main(String[] args) {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        ArrayList<Customer> customers = new ArrayList<>();
        ArrayList<String> rentals = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        int choice;

        do {
            System.out.println();
            System.out.println("1. Add a vehicle");
            System.out.println("2. Show all vehicles");
            System.out.println("3. Add a customer");
            System.out.println("4. Rent a vehicle");
            System.out.println("5. Show all rentals");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = in.nextInt();
            in.nextLine();

            if (choice == 1) {
                System.out.print("Type (1 car, 2 bike, 3 bus): ");
                int type = in.nextInt();
                in.nextLine();
                System.out.print("Plate: ");
                String plate = in.nextLine();
                System.out.print("Model: ");
                String model = in.nextLine();
                System.out.print("Daily rate: ");
                double rate = in.nextDouble();
                in.nextLine();

                if (type == 1) {
                    System.out.print("Seats: ");
                    int seats = in.nextInt();
                    in.nextLine();
                    vehicles.add(new Car(plate, model, rate, seats));
                } else if (type == 2) {
                    vehicles.add(new Bike(plate, model, rate));
                } else {
                    System.out.print("Capacity: ");
                    int cap = in.nextInt();
                    in.nextLine();
                    vehicles.add(new Bus(plate, model, rate, cap));
                }
                System.out.println("Added.");} else if (choice == 2) {
                if (vehicles.isEmpty()) {
                    System.out.println("No vehicles yet.");
                } else {
                    for (Vehicle v : vehicles) {
                        v.showInfo();
                    }
                }

            } else if (choice == 3) {
                System.out.print("Customer id: ");
                int id = in.nextInt();
                in.nextLine();
                System.out.print("Name: ");
                String name = in.nextLine();
                System.out.print("Phone: ");
                String phone = in.nextLine();
                customers.add(new Customer(id, name, phone));
                System.out.println("Customer added.");

            } else if (choice == 4) {
                System.out.print("Customer id: ");
                int id = in.nextInt();
                in.nextLine();
                Customer who = null;
                for (Customer c : customers) {
                    if (c.id == id) {
                        who = c;
                    }
                }
                if (who == null) {
                    System.out.println("No customer with that id.");
                } else {
                    System.out.print("Plate: ");
                    String plate = in.nextLine();
                    Vehicle found = null;
                    for (Vehicle v : vehicles) {
                        if (v.plate.equalsIgnoreCase(plate)) {
                            found = v;
                        }
                    }
                    if (found == null) {
                        System.out.println("No vehicle with that plate.");
                    } else {
                        System.out.print("Days: ");
                        int days = in.nextInt();
                        in.nextLine();
                        double total = found.calculateRent(days);
                        rentals.add(who.name + " (" + who.phone + ") rented " + found.model + " for " + days + " days: " + total + " EGP");
                        System.out.println("Total: " + total + " EGP");
                    }
                }

            } else if (choice == 5) {
                if (rentals.isEmpty()) {
                    System.out.println("No rentals yet.");
                } else {
                    for (String r : rentals) {
                        System.out.println(r);
                    }
                }
            }
        } while (choice != 0);

        System.out.println("Byyyyye.");
    }
}