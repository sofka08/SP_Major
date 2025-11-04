import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите числа для массива через пробел: ");
        String input = scanner.nextLine();
        String[] nums = input.split(" ");
        int[] massive = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            massive[i] = Integer.parseInt(nums[i]);
        }

        if (massive.length == 0) {
            System.out.println("Массив пуст, мажоритарный элемент не может быть найден.");
            return;
        }

        int major = massive[0];
        int count = 1;

        for (int i = 1; i < massive.length; i++){
            if (count == 0) {
                major = massive[i];
                count = 1;
            } else if (massive[i] == major) {
                count++;
            } else {
                count--;
            }
        }

        System.out.println("Найденный мажоритарный элемент: " + major);
    }
}

