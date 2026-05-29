public class Switch {
    public static void main(String[] args) {
        int day = 3;

        // Evaluate the variable 'day'
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday"); // This will execute
                break;
            case 4:
                System.out.println("Thursday");
                break;
            default:
                System.out.println("Invalid Day number");
        }
    }
}