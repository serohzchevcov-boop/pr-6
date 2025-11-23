import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Генерація
        for (int i = 0; i < n; i++) {
            arr[i] = r.nextInt(100); // 0..99
        }

        // Підрахунок
        int even = 0, odd = 0;
        for (int x : arr) {
            if (x % 2 == 0) even++;
            else odd++;
        }

        // Вивід
        System.out.print("Масив: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        System.out.println("Парних: " + even);
        System.out.println("Непарних: " + odd);
    }
}
