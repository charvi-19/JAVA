public class CarModel {

    // class : blueprint of the objeect
    // object : instance of the class
    // constructor: this is a special method which is used to initialize the object
    // 3 types
    // Default constructor
    // Parameterized constructor
    // Copy constructor
    // this keyword : this is a reference variable which is used to refer to the current object
    public void StartEngine() {
        System.out.println("Engine started.");
    }
    
    public void accelerate() {
        System.out.println("Car is accelerating.");
        // System.out.println("Current Speed: " + speed + " km/h");
    
    }

    public void brake() {
        System.out.println("Car is braking.");
        // speed = 0;
        // System.out.println("Current Speed: " + speed + " km/h");
    }   
    
    public String name;
    public String color;
    public String model;

    public CarModel(String name, String color, String model) {
        this.name = name;
        this.color = color;
        this.model = model;    }

    public void displayInfo() {
        System.out.println("Car Name: " + name);
        System.out.println("Car Color: " + color);
        // Add other info as needed
        System.out.println("Other Info: This is a standard car model.");
    }

    public static void main(String[] args) {
        CarModel myCar = new CarModel("Toyota Camry", "Red", "2022");
        CarModel yourCar = new CarModel("Honda Accord", "Blue", "2021");
        myCar.displayInfo();
        yourCar.displayInfo();
        myCar.StartEngine();
        myCar.accelerate();
        yourCar.StartEngine();
        yourCar.brake();        



    }
}