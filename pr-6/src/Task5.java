import java.util.Random;
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Введіть розмір масиву: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = r.nextInt(100);
        }

        System.out.print("Масив: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();

        System.out.print("Перевіряти на (1 - зростання, 2 - спадання): ");
        int mode = sc.nextInt();

        boolean ok = true;

        if (mode == 1) { // зростання
            for (int i = 1; i < n; i++)
                if (arr[i] < arr[i - 1]) ok = false;

            System.out.println(ok ? "Масив зростає." : "Масив НЕ зростає.");
        }
        else if (mode == 2) { // спадання
            for (int i = 1; i < n; i++)
                if (arr[i] > arr[i - 1]) ok = false;

            System.out.println(ok ? "Масив спадає." : "Масив НЕ спадає.");
        }
        else {
            System.out.println("Невірний вибір.");
        }
    }
}
