public class method{

    //this method add two numbers
    static int addNumbers(int a, int b) {
        int sum = a + b;
        return sum; // returned value
    }

    public static void main(String[] args) {
       //method calling
        int result = addNumbers(5, 10);
        
        System.out.println("Total Sum: " + result); // Output: 15
    }
}
