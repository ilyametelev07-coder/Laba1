import java.math.BigInteger;
import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Сколько чисел вывести?");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            return;
        }

        BigInteger a = BigInteger.ONE;
        BigInteger b = BigInteger.ONE;

        System.out.println("Цикл for");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            BigInteger sum = a.add(b);
            a = b;
            b = sum;
        }
        System.out.println();

        a = BigInteger.ONE;
        b = BigInteger.ONE;

        System.out.println("Цикл while");
        int i = 0;
        while (i < n) {
            System.out.print(a + " ");
            BigInteger sum = a.add(b);
            a = b;
            b = sum;
            i++;
        }
        System.out.println();
    }
}