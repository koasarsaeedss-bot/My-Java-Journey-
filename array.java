public class array {
    public static void main(String[] args) {
        // Create an array of Strings containing fruit names
        String[] fruits = {"Apple", "Banana", "Orange"};

        // Accessing a single element using its index
        System.out.println("First fruit is: " + fruits[0]); 

        // Loop through the entire array to print all elements
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Element at index " + i + ": " + fruits[i]);
        }
    }
}