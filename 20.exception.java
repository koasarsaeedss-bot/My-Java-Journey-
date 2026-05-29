import java.util.Scanner;
public class exception {
    public static int factorial (int n)
throws IllegalArgumentException{
    if (n<0)
    {
        throw new IllegalArgumentException ("negative number is restricted");
    }
int fact =1;
for (int i =1; i<=n; i++)
{
    fact = fact*i;
}
return fact;
}
public static void main(String[] args) {
    Scanner Sc = new Scanner (System.in);
System.out.println("entre n");
int input =Sc.nextInt();
try{
    System.out.println("Ans="  + factorial(input));

}
catch(IllegalArgumentException e){
    System.out.println(e.getMessage());
}
finally{
System.out.println("bye");
}


}
    
}
