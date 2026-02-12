import java.util.Scanner;

public class App_1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        int a = getNumber(scanner, "Введите первое число a: ");
        int b = getNumber(scanner, "Введите второе число b: ");

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        System.out.println("Сложение: " + (a + b));
        System.out.println("Вычетание: " + (a - b));
        System.out.println("Умножение: " + (a * b));
        if( b != 0) {
            System.out.println("Деление: " + (a / (double) b));
        } else {
            System.out.println("Делить на 0 нельзя");
        }
    }

    private static int getNumber(Scanner scanner, String promt) {
        while (true) {
            System.out.print(promt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Вы ввели не число, повторите ввод");
            }
        }
    }
}
