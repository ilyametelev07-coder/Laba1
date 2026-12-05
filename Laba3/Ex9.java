import java.util.Random;

public class Ex9 {
    public static void main(String[] args) {
        Random random = new Random();
        int[] numbers = new int[10];

        System.out.println("Массив");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(10);
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println("Минимум = " + min);
        System.out.print("Индексы: ");
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == min) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}