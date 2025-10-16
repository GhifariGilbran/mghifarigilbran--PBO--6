import java.util.Scanner;

public class LoopingPraktikum {

    static void primaDanBukanFor() {
        System.out.println("a) Bilangan prima (0-20) dan bukan prima:");
        System.out.print("Prima: ");
        boolean first = true;
        for (int n = 0; n <= 20; n++) {
            if (isPrime(n)) {
                if (!first) System.out.print(", ");
                System.out.print(n);
                first = false;
            }
        }
        System.out.println();
        System.out.print("Bukan prima: ");
        first = true;
        for (int n = 0; n <= 20; n++) {
            if (!isPrime(n)) {
                if (!first) System.out.print(", ");
                System.out.print(n);
                first = false;
            }
        }
        System.out.println("\n");
    }

    static boolean isPrime(int x) {
        if (x < 2) return false;
        if (x == 2) return true;
        if (x % 2 == 0) return false;
        for (int i = 3; i * i <= x; i += 2) {
            if (x % i == 0) return false;
        }
        return true;
    }

    static void ganjilGenapWhile() {
        System.out.println("b) Bilangan genap dan ganjil (0-20):");
        int i = 0;
        System.out.print("Genap: ");
        boolean first = true;
        while (i <= 20) {
            if (i % 2 == 0) {
                if (!first) System.out.print(", ");
                System.out.print(i);
                first = false;
            }
            i++;
        }
        System.out.println();
        i = 0;
        System.out.print("Ganjil: ");
        first = true;
        while (i <= 20) {
            if (i % 2 != 0) {
                if (!first) System.out.print(", ");
                System.out.print(i);
                first = false;
            }
            i++;
        }
        System.out.println("\n");
    }
    static void hurufZtoAdoWhile() {
        System.out.println("c) Huruf Z - A:");
        char c = 'Z';
        boolean first = true;
        do {
            if (!first) System.out.print(" ");
            System.out.print(c);
            first = false;
            c--;
        } while (c >= 'A');
        System.out.println("\n");
    }

    static void laguAnakAyamFor(int n) {
        System.out.println("d) Lagu \"Anak Ayam Turun N\": (n = " + n + ")");
        for (int k = n; k >= 0; k--) {
            if (k > 1) {
                System.out.println("Anak ayam turun " + k + ", mati satu tinggal " + (k - 1));
            } else if (k == 1) {
                System.out.println("Anak ayam turun 1, mati satu tinggal induknya");
            } else {
                System.out.println("Tidak ada anak ayam lagi.");
            }
        }
        System.out.println();
    }
    static void tabelPerkalian(int n) {
        if (n <= 0 || n > 10) {
            System.out.println("Nilai n harus antara 1 sampai 10.");
            return;
        }
        System.out.println("Tabel perkalian " + n + " x " + n + ":");
        // header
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
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        primaDanBukanFor();

        ganjilGenapWhile();

        hurufZtoAdoWhile();

        System.out.print("Masukkan N untuk lagu 'Anak Ayam Turun N' (contoh 5): ");
        int nLagu;
        try {
            nLagu = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            nLagu = 5;
        }
        laguAnakAyamFor(nLagu);

        System.out.print("Masukkan nilai n untuk tabel perkalian (1..10): ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            n = 4;  
        }
        tabelPerkalian(n);

        sc.close();
    }
}