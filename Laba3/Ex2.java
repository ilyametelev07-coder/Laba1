import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Введите название дня недели.");
        String day = input.nextLine().trim().toLowerCase();

        // if и else if
        int number = 0;
        if (day.equals("понедельник")) {
            number = 1;
        } else if (day.equals("вторник")) {
            number = 2;
        } else if (day.equals("среда")) {
            number = 3;
        } else if (day.equals("четверг")) {
            number = 4;
        } else if (day.equals("пятница")) {
            number = 5;
        } else if (day.equals("суббота")) {
            number = 6;
        } else if (day.equals("воскресенье")) {
            number = 7;
        }

        if (number == 0) {
            System.out.println("if — такого дня нет.");
        } else {
            System.out.println("if — номер " + number);
        }

        // switch
        switch (day) {
            case "понедельник": System.out.println("switch — номер 1"); break;
            case "вторник": System.out.println("switch — номер 2"); break;
            case "среда": System.out.println("switch — номер 3"); break;
            case "четверг": System.out.println("switch — номер 4"); break;
            case "пятница": System.out.println("switch — номер 5"); break;
            case "суббота": System.out.println("switch — номер 6"); break;
            case "воскресенье": System.out.println("switch — номер 7"); break;
            default: System.out.println("switch — такого дня нет.");
        }
    }
}