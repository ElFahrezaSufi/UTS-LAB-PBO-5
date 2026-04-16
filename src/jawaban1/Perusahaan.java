package jawaban1;

import java.util.ArrayList;

public class Perusahaan {
    private ArrayList<Karyawan> daftarKaryawan;

    public Perusahaan() {
        this.daftarKaryawan = new ArrayList<Karyawan>();
    }

    // Menambahkan karyawan baru setelah validasi ID unik dan gaji valid.
    public boolean tambahKaryawan(Karyawan karyawan) {
        if (karyawan == null) {
            return false;
        }

        if (karyawan.getId() == null || karyawan.getId().trim().isEmpty()) {
            return false;
        }

        if (this.cariKaryawanById(karyawan.getId()) != null) {
            return false;
        }

        if (karyawan.getGaji() < 0) {
            return false;
        }

        this.daftarKaryawan.add(karyawan);
        return true;
    }

    public boolean hapusKaryawan(String id) {
        Karyawan karyawan = this.cariKaryawanById(id);

        if (karyawan == null) {
            return false;
        }

        this.daftarKaryawan.remove(karyawan);
        return true;
    }

    public boolean ubahPosisiKaryawan(String id, String posisiBaru) {
        Karyawan karyawan = this.cariKaryawanById(id);

        if (karyawan == null) {
            return false;
        }

        karyawan.setPosisi(posisiBaru);
        return true;
    }

    public boolean ubahGajiKaryawan(String id, double gajiBaru) {
        Karyawan karyawan = this.cariKaryawanById(id);

        if (karyawan == null || gajiBaru < 0) {
            return false;
        }

        karyawan.setGaji(gajiBaru);
        return true;
    }

    public Karyawan cariKaryawanById(String id) {
        for (Karyawan karyawan : this.daftarKaryawan) {
            if (karyawan.getId().equals(id)) {
                return karyawan;
            }
        }

        return null;
    }

    public void tampilkanSemuaKaryawan() {
        if (this.daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }

        for (Karyawan karyawan : this.daftarKaryawan) {
            System.out.println(karyawan.tampilkanInfo());
        }
    }

    public double hitungTotalGaji() {
        double totalGaji = 0;

        for (Karyawan karyawan : this.daftarKaryawan) {
            totalGaji += karyawan.getGaji();
        }

        return totalGaji;
    }
}
