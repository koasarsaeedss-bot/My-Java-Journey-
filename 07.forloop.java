import java.util.Scanner;
public class table {
    public static void printTable(int num){
        for (int i=1; i<=10;i++)
            System.out.println(num+  "\t" +"*"+ "\t"+i + "\t"+"="+ "\t" +num*i);
    }
      public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Entre a number:");
        int num = sc.nextInt();
        printTable(num);
        }
    }
    

