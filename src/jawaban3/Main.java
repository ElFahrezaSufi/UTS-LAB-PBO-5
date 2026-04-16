package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotreBoard = new LotreBoard();

        System.out.println("Welcome to E-Lottery Gosok");
        lotreBoard.displayBoard();

        // Permainan berulang hingga pemain mengenai bom atau semua kotak aman berhasil dibuka.
        while (!lotreBoard.isGameOver()) {
            System.out.println();
            int[] tebakan = bacaTebakan(scanner, lotreBoard);
            int row = tebakan[0];
            int col = tebakan[1];

            if (lotreBoard.isKotakTerbuka(row, col)) {
                System.out.println("Kotak telah dibuka sebelumnya!");
                System.out.println("Kotak Aman");
                lotreBoard.displayBoard();
                continue;
            }

            boolean aman = lotreBoard.guess(row, col);

            if (aman) {
                if (lotreBoard.isMenang()) {
                    System.out.println("Selamat anda menang");
                } else {
                    System.out.println("Kotak Aman");
                }
            } else {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
            }

            lotreBoard.displayBoard();
        }

        scanner.close();
    }

    public static int[] bacaTebakan(Scanner scanner, LotreBoard lotreBoard) {
        while (true) {
            System.out.print("Masukkan tebakan anda (baris dan kolom) : ");
            String input = scanner.nextLine().trim();
            String[] potonganInput = input.split("\\s+");

            if (potonganInput.length != 2) {
                System.out.println("Input harus berisi 2 angka: baris dan kolom.");
                continue;
            }

            try {
                int row = Integer.parseInt(potonganInput[0]);
                int col = Integer.parseInt(potonganInput[1]);

                if (lotreBoard.isKoordinatValid(row, col)) {
                    return new int[] { row, col };
                }

                System.out.println("Koordinat tidak valid. Baris 0-3 dan kolom 0-4.");
            } catch (NumberFormatException e) {
                System.out.println("Input baris dan kolom harus berupa angka.");
            }
        }
    }
}
