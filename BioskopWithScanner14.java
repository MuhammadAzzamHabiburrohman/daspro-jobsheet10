import java.util.Scanner;

public class BioskopWithScanner14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int baris, kolom, menu;
        String nama, next;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = sc.nextLine();
            System.out.print("Masukkan baris: ");
            baris = sc.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = sc.nextInt();
            sc.nextLine();
             
            penonton[baris-1][kolom-1] = nama;
            
            System.out.print("Input penonton lainnya? (y/n): ");
            next = sc.nextLine();

            if (next.equalsIgnoreCase("n")) {
                break;
            }

            while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("ketik 1 untuk  menginput data penonton");
            System.out.println("ketik 2 untuk menampilkan daftar penonton");
            System.out.println("ketik 3 untuk exit");
            System.out.print("Pilih menu: ");
            menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                System.out.print("Masukkan nama: ");
                nama = sc.nextLine();

                while (true) {
                    System.out.print("Masukkan baris: ");
                    baris = sc.nextInt();
                    System.out.print("Masukkan kolom: ");
                    kolom = sc.nextInt();
                    sc.nextLine();

                    if (baris < 1 || baris > penonton.length
                            || kolom < 1 || kolom > penonton[0].length) {
                        System.out.println("Kursi tidak tersedia \n Baris 1-" + penonton.length + ", \n kolom 1-" + penonton[0].length + ". silakan input ulang.");
                        continue;
                    }

                
                    if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println("kursi sudah diisi oleh " + penonton[baris - 1][kolom - 1] + ". silakan pilih kursi lain.");
                        continue;
                    }

                    penonton[baris - 1][kolom - 1] = nama;
                    System.out.println("Data penonton berhasil disimpan.");
                    break;
                }

            } else if (menu == 2) {
                System.out.println("\nDaftar penonton:");
                for (int i = 0; i < penonton.length; i++) {
                    for (int j = 0; j < penonton[i].length; j++) {
                        if (penonton[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(penonton[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }

            } else if (menu == 3) {
                System.out.println("Terima kasih");
                break;

            } else {
                System.out.println("Menu tidak valid!");
            }
        }
    }
  }
}