import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //khai báo biến tĩnh pi
        double A, r;

        r = scanner.nextDouble();
        A = Math.PI * r* r;

        System.out.printf("A = %.2f",A);
    }
}