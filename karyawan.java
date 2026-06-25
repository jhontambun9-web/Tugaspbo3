package com.mycompany.tugaspbo3;

public class karyawan {
    String idKaryawan;
    String nama;
    String departemen;
    String jabatan;
    double gaji;

    public karyawan() {
        this.idKaryawan = "";
        this.nama = "";
        this.departemen = "";
        this.jabatan = "";
        this.gaji = 0.0;
    }

    public karyawan(String idKaryawan, String nama) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.departemen = "Belum Ditentukan";
        this.jabatan = "Staff";
        this.gaji = 0.0;
    }

    public karyawan(String idKaryawan, String nama, String departemen, String jabatan, double gaji) {
        this.idKaryawan = idKaryawan;
        this.nama = nama;
        this.departemen = departemen;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }

    public void create() {
        System.out.println("INSERT INTO karyawan (idKaryawan, nama, departemen, jabatan, gaji) VALUES ('" + this.idKaryawan + "', '" + this.nama + "', '" + this.departemen + "', '" + this.jabatan + "', " + this.gaji + ");");
    }

    public String read() {
        return "SELECT * FROM karyawan WHERE idKaryawan = '" + this.idKaryawan + "';";
    }

    public void update(double gajiBaru) {
        this.gaji = gajiBaru;
        System.out.println("UPDATE karyawan SET gaji = " + this.gaji + " WHERE idKaryawan = '" + this.idKaryawan + "';");
    }

    public boolean delete() {
        System.out.println("DELETE FROM karyawan WHERE idKaryawan = '" + this.idKaryawan + "';");
        return true;
    }
}