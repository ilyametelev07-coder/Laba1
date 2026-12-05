public class Ex8 {
    public static void main(String[] args) {
        char[] letters = new char[10];
        char letter = 'A';
        int i = 0;

        while (i < letters.length) {
            if (letter != 'A' && letter != 'E' && letter != 'I') {
                letters[i] = letter;
                i++;
            }
            letter++;
        }

        for (int j = 0; j < letters.length; j++) {
            System.out.print(letters[j] + " ");
        }
        System.out.println();
    }
}