public class LoopsDemo {
    public static void main(String[] args) {

        // For loop: Print 1 to 10
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // While loop: Print even numbers 2 to 20
        int j = 2;
        while (j <= 20) {
            System.out.print(j + " ");
            j += 2;
        }
        System.out.println();

        // Do-while loop: Print 10 to 1
        int k = 10;
        do {
            System.out.print(k + " ");
            k--;
        } while (k >= 1);
    }
}
