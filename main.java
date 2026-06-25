package com.mycompany.tugaspbo3;

public class main {
    public static void main(String[] args) {
        karyawan karyawan1 = new karyawan();
        
        karyawan karyawan2 = new karyawan("K002", "Prabowo Subianto");
        
        karyawan karyawan3 = new karyawan("K003", "Alvin", "Keuangan", "Analis", 5500000);

        karyawan1.create();
        
        System.out.println(karyawan2.read());
        
        karyawan3.update(6000000);
        
        karyawan2.delete();

        manajer manajer1 = new manajer("M001", "Agus Subianto", "Pemasaran", "Kepala Divisi", 15000000, 5000000, "Mobil Dinas SUV");

        manajer1.create();
        System.out.println(manajer1.read());
        manajer1.update(16000000);
        manajer1.setTunjangan(5500000);
        System.out.println(manajer1.getFasilitas());
        manajer1.delete();
    }
}