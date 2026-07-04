class Animal {
    int feet;
    int ears;
    int eyes;
    int tails;

    Animal(int feet, int ears, int eyes, int tails) {
        this.feet = feet;
        this.ears = ears;
        this.eyes = eyes;
        this.tails = tails;
    }

    void sound() {
        System.out.println("Animal makes a sound.");
    }

    void feeding() {
        System.out.println("Animal is feeding.");
    }

    void printProperties() {
        System.out.println("Feet: " + feet);
        System.out.println("Ears: " + ears);
        System.out.println("Eyes: " + eyes);
        System.out.println("Tails: " + tails);
    }
}

class Cat {
    Animal animal;

    Cat() {
        animal = new Animal(4, 2, 2, 1);
    }

    void sound() {
        System.out.println("Cat meows.");
    }

    void feeding() {
        System.out.println("Cat eats fish.");
    }

    void printProperties() {
        System.out.println("Cat Properties:");
        animal.printProperties();
    }
}

class Dog {
    Animal animal;

    Dog() {
        animal = new Animal(4, 2, 2, 1);
    }

    void sound() {
        System.out.println("Dog barks.");
    }

    void feeding() {
        System.out.println("Dog eats bones.");
    }

    void printProperties() {
        System.out.println("Dog Properties:");
        animal.printProperties();
    }
}

public class inher {
    public static void main(String[] args) {
        Cat cat = new Cat();
        Dog dog = new Dog();

        cat.printProperties();
        cat.sound();
        cat.feeding();

        System.out.println();

        dog.printProperties();
        dog.sound();
        dog.feeding();
    }
}              