 // Abstract Class
abstract class computer {
    // Abstract Method 
    abstract void turnOn(); 
}

// Child Class
class Laptop extends computer {
   
    void turnOn() {
        System.out.println("Laptop turns on with power button");
    }
}

public class abstractmethod {
    public static void main(String[] args) {
        Laptop mac = new Laptop();
        mac.turnOn();
    }
}
