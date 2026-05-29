abstract class shape {

    public abstract void print();
}

public class circle extends shape {

    private int radius;

    public circle(final int r) {

        this.radius = r;
    }

    public void print() {

        int range = 2 * this.radius;

        for (int i = 0; i <= range; i++) {

            for (int j = 0; j <= range; j++) {

                double distance = Math.hypot(i - this.radius, j - this.radius);

                if (distance < this.radius) {

                    System.out.print("*");
                }

                else {

                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        shape circle = new circle(6);

        circle.print();
    }
}