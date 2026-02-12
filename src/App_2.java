import java.util.Scanner;

public class App_2 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первую строку a: ");
        String str_a = scanner.nextLine();
        System.out.println("Введите вторую строку b: ");
        String str_b = scanner.nextLine();
        System.out.println(str_a.equals(str_b) ? "Строки идентичны" : "Строки неидентичны");
    }
}
