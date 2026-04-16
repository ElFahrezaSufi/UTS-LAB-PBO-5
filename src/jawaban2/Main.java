package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalKendaraanFinal = 0;
        double totalBiayaFinal = 0;

        System.out.println("======== Welcome to ParkingChan ========");
        System.out.println();

        // Perulangan utama berjalan selama pengguna masih ingin menambah kendaraan.
        while (true) {
            String jenisKendaraan = bacaJenisKendaraan(scanner);
            Kendaraan kendaraan = new Kendaraan(jenisKendaraan);

            String metodeDurasi = bacaMetodeDurasi(scanner);

            double totalBiaya;
            if (metodeDurasi.equalsIgnoreCase("Manual")) {
                int durasi = bacaDurasiManual(scanner);
                totalBiaya = kendaraan.hitungBiayaParkir(durasi);
            } else {
                int jamMasuk = bacaJam(scanner, "Enter entry time : ");
                int jamKeluar = bacaJamKeluar(scanner, jamMasuk);
                totalBiaya = kendaraan.hitungBiayaParkir(jamMasuk, jamKeluar);
            }

            System.out.println();
            kendaraan.tampilkanRingkasan(totalBiaya);
            System.out.println();

            totalKendaraanFinal++;
            totalBiayaFinal += totalBiaya;

            String tambahLagi = bacaTambahLagi(scanner);
            System.out.println();

            if (tambahLagi.equalsIgnoreCase("n")) {
                break;
            }
        }

        System.out.println("======== FINAL REPORT ========");
        System.out.println("Total Vehicle Final      : " + totalKendaraanFinal);
        System.out.println("Total Parking Fees Final : " + totalBiayaFinal);
        System.out.println("Thank You.....");

        scanner.close();
    }

    public static String bacaJenisKendaraan(Scanner scanner) {
        while (true) {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenisKendaraan = scanner.nextLine().trim();

            if (jenisKendaraan.equalsIgnoreCase("motor")
                    || jenisKendaraan.equalsIgnoreCase("mobil")
                    || jenisKendaraan.equalsIgnoreCase("truk")) {
                return jenisKendaraan;
            }

            System.out.println("Jenis kendaraan tidak valid. Silakan pilih Motor, Mobil, atau Truk.");
        }
    }

    public static String bacaMetodeDurasi(Scanner scanner) {
        while (true) {
            System.out.print("Enter Duration (Manual/Time): ");
            String metodeDurasi = scanner.nextLine().trim();

            if (metodeDurasi.equalsIgnoreCase("Manual") || metodeDurasi.equalsIgnoreCase("Time")) {
                return metodeDurasi;
            }

            System.out.println("Metode durasi tidak valid. Pilih Manual atau Time.");
        }
    }

    public static String bacaTambahLagi(Scanner scanner) {
        while (true) {
            System.out.print("Add another vehicle? (y/n): ");
            String tambahLagi = scanner.nextLine().trim();

            if (tambahLagi.equalsIgnoreCase("y") || tambahLagi.equalsIgnoreCase("n")) {
                return tambahLagi;
            }

            System.out.println("Input tidak valid. Masukkan hanya y atau n.");
        }
    }

    public static int bacaDurasiManual(Scanner scanner) {
        while (true) {
            System.out.print("Enter Duration (in hour): ");
            String inputDurasi = scanner.nextLine().trim();

            try {
                int durasi = Integer.parseInt(inputDurasi);

                if (durasi > 0) {
                    return durasi;
                }

                System.out.println("Durasi harus lebih dari 0 jam.");
            } catch (NumberFormatException e) {
                System.out.println("Input durasi harus berupa angka bulat.");
            }
        }
    }

    public static int bacaJam(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String inputJam = scanner.nextLine().trim();

            try {
                int jam = Integer.parseInt(inputJam);

                if (jam >= 0 && jam <= 23) {
                    return jam;
                }

                System.out.println("Jam harus berada pada rentang 0 sampai 23.");
            } catch (NumberFormatException e) {
                System.out.println("Input jam harus berupa angka bulat.");
            }
        }
    }

    public static int bacaJamKeluar(Scanner scanner, int jamMasuk) {
        while (true) {
            int jamKeluar = bacaJam(scanner, "Enter exit time : ");

            if (jamKeluar != jamMasuk) {
                return jamKeluar;
            }

            System.out.println("Jam keluar tidak boleh sama dengan jam masuk.");
            System.out.println("Jika melewati tengah malam, masukkan jam pada hari berikutnya (0-23). ");
        }
    }
}
