import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Сколько чисел сложить?");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Количество должно быть больше нуля.");
            return;
        }

        int found = 0;
        long sum = 0;

        System.out.println("Цикл for");
        for (long number = 1; found < n; number++) {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum = sum + number;
                found++;
            }
        }
        System.out.println();
        System.out.println("Сумма = " + sum);

        found = 0;
        sum = 0;
        long number = 1;

        System.out.println("Цикл while");
        while (found < n) {
            if (number % 5 == 2 || number % 3 == 1) {
                System.out.print(number + " ");
                sum = sum + number;
                found++;
            }
            number++;
        }
        System.out.println();
        System.out.println("Сумма = " + sum);
    }
}