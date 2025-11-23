import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введіть кількість кутів: ");
        int n = sc.nextInt();

        int[] angles = new int[n];
        int sum = 0;

        System.out.println("Введіть кути багатокутника:");
        for (int i = 0; i < n; i++) {
            angles[i] = sc.nextInt();
            sum += angles[i];
        }

        int theoreticalSum = 180 * (n - 2);

        System.out.println("Сума введених кутів = " + sum);
        System.out.println("Теоретична сума = " + theoreticalSum);

        if (sum == theoreticalSum)
            System.out.println("Такий багатокутник МОЖЕ існувати.");
        else
            System.out.println("Такий багатокутник НЕ може існувати.");
    }
}
