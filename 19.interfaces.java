  interface A {
    void show();

    
}
 interface B{
    void display();
}
class test implements A, B{
    public void show(){
        System.out.println("show me ");
    }
    public void display(){
        System.out.println("display the results only");
    }
}
public class interfaces{
    public static void main(String[] args) {
        A a= new test ();
        a.show();
    }

}
