package jawaban1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Perusahaan perusahaan = new Perusahaan();

        // Program dijalankan dalam loop agar pengguna dapat memilih menu berkali-kali.
        while (true) {
            tampilkanMenu();
            System.out.print("Masukkan pilihan: ");
            String pilihan = scanner.nextLine();

            if (pilihan.equals("1")) {
                tambahKaryawan(scanner, perusahaan);
            } else if (pilihan.equals("2")) {
                hapusKaryawan(scanner, perusahaan);
            } else if (pilihan.equals("3")) {
                ubahPosisi(scanner, perusahaan);
            } else if (pilihan.equals("4")) {
                ubahGaji(scanner, perusahaan);
            } else if (pilihan.equals("5")) {
                perusahaan.tampilkanSemuaKaryawan();
                System.out.println("Total gaji seluruh karyawan: Rp" + perusahaan.hitungTotalGaji());
            } else if (pilihan.equals("6")) {
                System.out.println("Terima kasih telah menggunakan sistem.");
                break;
            } else {
                System.out.println("Pilihan tidak valid.");
            }

            System.out.println();
        }

        scanner.close();
    }

    public static void tampilkanMenu() {
        System.out.println("=== SISTEM MANAJEMEN KARYAWAN ===");
        System.out.println("1. Tambah Karyawan");
        System.out.println("2. Hapus Karyawan");
        System.out.println("3. Ubah Posisi");
        System.out.println("4. Ubah Gaji");
        System.out.println("5. Tampilkan Semua Karyawan");
        System.out.println("6. Keluar");
    }

    // Menambahkan data karyawan baru dengan validasi sederhana pada input.
    public static void tambahKaryawan(Scanner scanner, Perusahaan perusahaan) {
        System.out.print("Masukkan ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Masukkan Nama: ");
        String nama = scanner.nextLine().trim();
        System.out.print("Masukkan Posisi: ");
        String posisi = scanner.nextLine().trim();
        System.out.print("Masukkan Gaji: ");
        double gaji = bacaGaji(scanner);

        Karyawan karyawanBaru = new Karyawan(id, nama, posisi, gaji);

        if (perusahaan.tambahKaryawan(karyawanBaru)) {
            System.out.println("Karyawan berhasil ditambahkan.");
        } else {
            System.out.println("Gagal menambahkan karyawan. Periksa ID unik dan data input.");
        }
    }

    public static void hapusKaryawan(Scanner scanner, Perusahaan perusahaan) {
        System.out.print("Masukkan ID karyawan yang akan dihapus: ");
        String id = scanner.nextLine().trim();

        if (perusahaan.hapusKaryawan(id)) {
            System.out.println("Karyawan berhasil dihapus.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public static void ubahPosisi(Scanner scanner, Perusahaan perusahaan) {
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine().trim();
        System.out.print("Masukkan posisi baru: ");
        String posisiBaru = scanner.nextLine().trim();

        if (perusahaan.ubahPosisiKaryawan(id, posisiBaru)) {
            System.out.println("Posisi berhasil diubah.");
        } else {
            System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
        }
    }

    public static void ubahGaji(Scanner scanner, Perusahaan perusahaan) {
        System.out.print("Masukkan ID karyawan: ");
        String id = scanner.nextLine().trim();
        System.out.print("Masukkan gaji baru: ");
        double gajiBaru = bacaGaji(scanner);

        if (perusahaan.ubahGajiKaryawan(id, gajiBaru)) {
            System.out.println("Gaji berhasil diubah.");
        } else {
            System.out.println("Gagal mengubah gaji. ID tidak ditemukan atau gaji tidak valid.");
        }
    }

    public static double bacaGaji(Scanner scanner) {
        while (true) {
            String inputGaji = scanner.nextLine().trim();

            try {
                double gaji = Double.parseDouble(inputGaji);

                if (gaji < 0) {
                    System.out.print("Gaji tidak boleh negatif. Masukkan ulang gaji: ");
                } else {
                    return gaji;
                }
            } catch (NumberFormatException e) {
                System.out.print("Input gaji harus berupa angka. Masukkan ulang gaji: ");
            }
        }
    }
}
