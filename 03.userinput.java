import java.util.Scanner;
public class userinput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.println("Entre number 1 ");
    int num =  sc.nextInt();
    System.out.println("Entre number 2 "); 
    int num2= sc.nextInt();
    int sum= num+num2;
    System.out.println("the sum of two numbers are = "+sum);

        }
}
