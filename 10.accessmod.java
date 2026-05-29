class Student {
    // Private variable: Ise class ke bahar se direct change nahi kiya ja sakta
    private String name;

    // SETTER: Name ki value set (assign) karne ke liye
    public void setName(String newName) {
        this.name = newName;
    }

    // GETTER: Name ki value ko wapas lene (read karne) ke liye
    public String getName() {
        return this.name;
    }
}

public class accessmod {
    public static void main(String[] args) {
        // 1. Student ka object banaya
        Student s = new Student();

        // 2. Setter ka use karke naam "Rahul" set kiya
        s.setName("kosar");

        // 3. Getter ka use karke naam print kiya
        System.out.println("Student Name: " + s.getName());
    }
}