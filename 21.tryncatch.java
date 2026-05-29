import java.util.Scanner;
public class quardratic {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        try{
             System.out.println("Entre a ");
        double a=input.nextDouble();
        System.out.println("entre the b");
        double b=input.nextDouble();
        System.out.println("entre c");
        double c =input.nextDouble();
        
        double discriminant =(b*b)-(4*a*c);
        if (discriminant<0){
            throw new IllegalArgumentException("roots are imagimary not allowed");
        }
        double root1=(-b+Math.sqrt(discriminant))/(2*a);
        double root2=(-b-Math.sqrt(discriminant))/(2*a);
        System.out.println("root1= " +root1);
        System.out.println("root2= " +root2);
    }
      catch(IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
finally{
    System.out.println("wowowow!!");
}
    }

    
}
