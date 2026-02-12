public class App_3 {
    public static void main(String[] args) throws Exception {
        int[] array_number = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Массив: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]");
        System.out.println("Четные числа массива: ");
        for(int num : array_number) {
            if(num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
    }
}
