import java.util.Scanner;

public class Tugas14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[10][6];
        int total;
        double rata;

        for (int i = 0; i < 10; i++) {
            System.out.println("Responden " + (i + 1));
            for (int j = 0; j < 6; j++) {
                while (true) {
                    System.out.print("  Pertanyaan " + (j + 1) + " (1-5): ");
                    survei[i][j] = sc.nextInt();
                    if (survei[i][j] < 1 || survei[i][j] > 5) {
                        System.out.println("  Nilai harus 1-5, ulangi!");
                    } else {
                        break;
                    }
                }
            }
        }

        System.out.println("\nRata-rata tiap responden");
        for (int i = 0; i < 10; i++) {
            total = 0;
            for (int j = 0; j < 6; j++) {
                total += survei[i][j];
            }
            rata = total / 6.0;
            System.out.printf("Responden %d: %.2f%n", i + 1, rata);
        }

        System.out.println("\nRata-rata tiap pertanyaan");
        for (int j = 0; j < 6; j++) {
            total = 0;
            for (int i = 0; i < 10; i++) {
                total += survei[i][j];
            }
            rata = total / 10.0;
            System.out.printf("Pertanyaan %d: %.2f%n", j + 1, rata);
        }

        sc.close();
    }
}