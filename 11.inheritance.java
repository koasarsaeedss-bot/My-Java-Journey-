class vehicle{
  vehicle(String brand, int speed){
    System.out.println("brand"+brand);
   System.out.println("speed" +speed );
   System.out.println("i am model that have these qulaities");
   
  }

}
class car extends vehicle {
    car(){
        super("toyota", 180);
        System.out.println("i am the  car with these qualitied");
    }
}
public class add{
    public static void main(String[] args) {
        car c =new car();
    }
}

