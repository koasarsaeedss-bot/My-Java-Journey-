class MathOperation {

    int add(int a, int b){
        return a + b;
    }

    int add(int a, int b, int c){
        return a + b + c;
    }
}

public class methdoverlaod {
    public static void main(String[] args) {

        MathOperation obj = new MathOperation();

        System.out.println(obj.add(2,3));
        System.out.println(obj.add(2,3,4));
    }
}
    

