public class Plaq {
    class Vehicle {
        String door;
        String colour;
        String model;
        int engineSpeed;

        public Vehicle(String door, String colour, String model, int engineSpeed) {
            this.door = door;
            this.colour = colour;
            this.model = model;
            this.engineSpeed = engineSpeed;
        }
    }

    class Car extends Vehicle {
        public Car(String door, String colour, String model, int engineSpeed) {
            super(door, colour, model, engineSpeed);
        }
    }

    class Truck extends Vehicle {
        public Truck(String door, String colour, String model, int engineSpeed) {
            super(door, colour, model, engineSpeed);
        }
    }

    class Bike extends Vehicle {
        public Bike(String door, String colour, String model, int engineSpeed) {
            super(door, colour, model, engineSpeed);
        }
    }
    
}
