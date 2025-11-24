import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Do jakiego rozmiaru (n)? (domyślnie 10): ");
        int n;
        try { n = Integer.parseInt(sc.nextLine().trim()); if (n <= 0) n = 10; }
        catch (Exception e) { n = 10; }

        System.out.print("    ");
        for (int j = 1; j <= n; j++) System.out.printf("%4d", j);
        System.out.println();
        System.out.print("    ");
        for (int j = 1; j <= n; j++) System.out.print("----");
        System.out.println();

        for (int i = 1; i <= n; i++) {
            System.out.printf("%3d|", i);
            for (int j = 1; j <= n; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        sc.close();
    }
}
