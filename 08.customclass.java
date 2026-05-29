
class Car {
    String brand; // Attribute (Variable)

    void startEngine() { // Behavior (Method)
        System.out.println(brand + " finally car has started");
    }
}

public class customclass {
    public static void main(String[] args) {
       
        Car myCar = new Car();
        
        myCar.brand = "Toyota";
        
        
        myCar.startEngine();
    }
}
