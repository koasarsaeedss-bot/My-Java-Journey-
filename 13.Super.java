// Parent Class
class Animal {
    String color = "White";

    void eat() {
        System.out.println("Animal is eating...");
    }
}

// Child Class
class Dog extends Animal {
    String color = "Black"; // Same variable name as parent

    void printColor() {
        System.out.println("Dog color: " + color);       // Child class ka color print karega (Black)
        System.out.println("Animal color: " + super.color); // Parent class ka color print karega (White)
    }

    void eat() {
        System.out.println("Dog is eating bread...");
    }

    void display() {
        super.eat(); // Parent class ka eat() method call hoga
        eat();       // Current (Dog) class ka eat() method call hoga
    }
}

public class Super {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.printColor();
        System.out.println("-------------------");
        d.display();
    }
}
    

