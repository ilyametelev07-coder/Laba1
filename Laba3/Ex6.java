import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите размер массива.");

        if (!input.hasNextInt()) {
            System.out.println("Размер должен быть целым числом.");
            return;
        }

        int size = input.nextInt();
        if (size <= 0) {
            System.out.println("Размер должен быть больше нуля.");
            return;
        }

        long[] numbers = new long[size];
        long number = 2;

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = number;
            number = number + 5;
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
}
