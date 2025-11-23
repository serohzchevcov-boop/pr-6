import java.util.Random;
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = r.nextInt(50);
        }

        System.out.print("Початковий масив: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        System.out.print("Введіть значення для пошуку: ");
        int find = sc.nextInt();

        System.out.print("Введіть нове значення: ");
        int replace = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (arr[i] == find) {
                arr[i] = replace;
                found = true;
            }
        }

        if (!found) System.out.println("Значення не знайдено.");
        else System.out.println("Заміна виконана.");

        System.out.print("Новий масив: ");
        for (int x : arr) System.out.print(x + " ");
    }
}
