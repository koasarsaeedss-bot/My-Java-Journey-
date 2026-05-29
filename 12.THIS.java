class Student {
    String name; 

    Student(String name) {
        this.name = name; 
    }

    void display() {
        System.out.println("Student Name: " + this.name);
    }
}

public class THIS {
    public static void main(String[] args) {
        Student s1 = new Student("Ali");
        s1.display();
    }
}