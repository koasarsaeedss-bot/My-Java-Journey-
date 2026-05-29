class Phone {
    void show() {
        System.out.println("Normal Phone is running...");
    }
}

class SmartPhone extends Phone {
    @Override
    void show() {
        System.out.println("SmartPhone is running with advanced features...");
    }
}

public class dynamicmethdispatch {
    public static void main(String[] args) {
        // Parent class reference variable pointing to a Child class object
        Phone myPhone = new SmartPhone();
        
        // Java decides at runtime to call the Child class method
        myPhone.show(); 
    }
}