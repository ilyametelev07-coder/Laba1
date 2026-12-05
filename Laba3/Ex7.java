public class Ex7 {
    public static void main(String[] args) {
        int size = 10;
        char[] letters = new char[size];

        for (int i = 0; i < size; i++) {
            letters[i] = (char) ('a' + 2 * i);
        }

        System.out.println("Прямой порядок");
        for (int i = 0; i < size; i++) {
            System.out.print(letters[i] + " ");
        }
        System.out.println();

        System.out.println("Обратный порядок");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(letters[i] + " ");
        }
        System.out.println();
    }
}