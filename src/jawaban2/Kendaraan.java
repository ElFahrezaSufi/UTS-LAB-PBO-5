package jawaban2;

public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;

    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = normalisasiJenis(jenisKendaraan);
        this.durasiParkir = 0;
    }

    public String getJenisKendaraan() {
        return this.jenisKendaraan;
    }

    public int getDurasiParkir() {
        return this.durasiParkir;
    }

    // Overloading method: hitung biaya ketika durasi diinput langsung dalam jam.
    public double hitungBiayaParkir(int durasiParkir) {
        this.durasiParkir = durasiParkir;
        return hitungTotalDenganDiskon();
    }

    // Overloading method: hitung biaya berdasarkan jam masuk dan jam keluar.
    public double hitungBiayaParkir(int jamMasuk, int jamKeluar) {
        // Jika jam keluar lebih kecil dari jam masuk, diasumsikan kendaraan keluar di hari berikutnya.
        if (jamKeluar > jamMasuk) {
            this.durasiParkir = jamKeluar - jamMasuk;
        } else {
            this.durasiParkir = (24 - jamMasuk) + jamKeluar;
        }

        return hitungTotalDenganDiskon();
    }

    public void tampilkanRingkasan(double totalBiaya) {
        System.out.println("---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type   : " + this.jenisKendaraan);
        System.out.println("Parking Time   : " + this.durasiParkir + " hour(s)");
        System.out.println("Total Fee      : Rp" + totalBiaya);
    }

    private double hitungTotalDenganDiskon() {
        double totalBiaya = this.getTarifPerJam() * this.durasiParkir;

        if (this.durasiParkir > 5) {
            totalBiaya = totalBiaya - (totalBiaya * 0.1);
        }

        return totalBiaya;
    }

    private double getTarifPerJam() {
        if (this.jenisKendaraan.equals("Motor")) {
            return 2000;
        } else if (this.jenisKendaraan.equals("Mobil")) {
            return 5000;
        }

        return 10000;
    }

    private String normalisasiJenis(String jenisKendaraan) {
        if (jenisKendaraan == null) {
            return "Motor";
        }

        String jenis = jenisKendaraan.trim().toLowerCase();

        if (jenis.equals("motor")) {
            return "Motor";
        } else if (jenis.equals("mobil")) {
            return "Mobil";
        } else if (jenis.equals("truk")) {
            return "Truk";
        }

        return "Motor";
    }
}
