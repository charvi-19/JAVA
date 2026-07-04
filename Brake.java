public class Brake {
    
    
/* create a class  whoose name is car now car has some attributes like color, model, and speed, engine power,
type, price, and some members like startEngine(), accelaration(), brake(), viewCardetails().
Now you need you need to create two objects Car class whose name is bmw and ferrai, in bmw assign the value
with the obj name and in ferrari use constructor to assign the value and after create one more ferrari who is
know ferrari2 has same property as ferari1.
 */

}

class Car {
    String model;
    String doors;
    String color;
    String engine;

    // Constructor
    public Car(String model, String doors, String color, String engine) {
        this.model = model;
        this.doors = doors;
        this.color = color;
        this.engine = engine;
    }

    // Method to display car details
    public void displayDetails() {
        System.out.println("Model: " + model);
        System.out.println("Doors: " + doors);
        System.out.println("Color: " + color);
        System.out.println("Engine: " + engine);
    }
}