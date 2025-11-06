package kendaraan;

// ----------------------------------------
// Superclass: Vehicle
// ----------------------------------------
class Vehicle {
    String brand;

    // Constructor
    Vehicle(String brand) {
        this.brand = brand;
    }

    // Method yang akan dioverride di subclass
    void start() {
        System.out.println("Vehicle starts");
    }
}

// ----------------------------------------
// Subclass: Car
// ----------------------------------------
class Car extends Vehicle {
    Car(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " car starts with a key.");
    }
}

// ----------------------------------------
// Subclass: Motorcycle
// ----------------------------------------
class Motorcycle extends Vehicle {
    Motorcycle(String brand) {
        super(brand);
    }

    @Override
    void start() {
        System.out.println(brand + " motorcycle starts with a button.");
    }
}

// ----------------------------------------
// Class utama (main program)
// ----------------------------------------
public class Latihan1 {
    public static void main(String[] args) {
        // Membuat array Vehicle yang berisi objek Car dan Motorcycle
        Vehicle[] vehicles = {
            new Car("Toyota"),
            new Motorcycle("Honda"),
            new Car("Suzuki"),
            new Motorcycle("Yamaha")
        };

        // Menjalankan start() pada tiap kendaraan
        for (Vehicle v : vehicles) {
            v.start(); // Polymorphism: memanggil versi sesuai objek aslinya
        }
    }
}