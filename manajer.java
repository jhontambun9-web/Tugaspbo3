package com.mycompany.tugaspbo3;
class manajer extends karyawan {
    double tunjangan;
    String fasilitasKendaraan;

    public manajer(String idKaryawan, String nama, String departemen, String jabatan, double gaji, double tunjangan, String fasilitasKendaraan) {
        super(idKaryawan, nama, departemen, jabatan, gaji);
        this.tunjangan = tunjangan;
        this.fasilitasKendaraan = fasilitasKendaraan;
    }

    public void setTunjangan(double tunjanganBaru) {
        this.tunjangan = tunjanganBaru;
        System.out.println("Tunjangan manajer " + this.nama + " diubah menjadi: " + this.tunjangan);
    }

    public String getFasilitas() {
        return "Fasilitas kendaraan untuk " + this.nama + " adalah " + this.fasilitasKendaraan;
    }
}