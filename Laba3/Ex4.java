import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите два целых числа.");
        int a = input.nextInt();
        int b = input.nextInt();

        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        System.out.println("Цикл for");
        for (long i = a; i <= b; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("Цикл do-while");
        long i = a;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= b);
        System.out.println();
    }
}