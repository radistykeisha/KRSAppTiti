package com.mycompany.krsapptiti;

import java.util.ArrayList;
import java.util.Scanner;

// Class data mata kuliah
class MataKuliah {
    String kode;
    String nama;
    int sks;

    public MataKuliah(String kode, String nama, int sks) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
    }

    public int getSks() {
        return sks;
    }

    public String toString() {
        return kode + " - " + nama + " (" + sks + " SKS)";
    }
}

// Class data mahasiswa
class Mahasiswa {
    String nim;
    String nama;
    ArrayList<MataKuliah> daftarMK = new ArrayList<>();
    final int BATAS_SKS = 24;

    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void tambahMK(MataKuliah mk) {
        int total = hitungTotalSks();

        if (total + mk.getSks() > BATAS_SKS) {
            System.out.println(">> SKS melebihi batas 24. MK tidak bisa ditambahkan.");
            return;
        }

        daftarMK.add(mk);
        System.out.println(">> MK berhasil ditambahkan.");
    }

    private int hitungTotalSks() {
        int total = 0;
        for (MataKuliah mk : daftarMK) {
            total += mk.getSks();
        }
        return total;
    }

    public void cetakKRS() {
        System.out.println("\n================= KRS MAHASISWA =================");
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("-------------------------------------------------");
        System.out.println("Mata Kuliah yang Diambil:");

        if (daftarMK.isEmpty()) {
            System.out.println("(Belum mengambil mata kuliah)");
        } else {
            for (int i = 0; i < daftarMK.size(); i++) {
                System.out.println((i + 1) + ". " + daftarMK.get(i));
            }
        }

        System.out.println("-------------------------------------------------");
        System.out.println("Total SKS : " + hitungTotalSks());
        System.out.println("TTD KPS   : _________________________");
        System.out.println("=================================================\n");
    }
}

// Class utama
public class KRSAppTiti {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Aplikasi Pengisian KRS ===");
        System.out.print("Masukkan NIM  : ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();

        Mahasiswa mhs = new Mahasiswa(nim, nama);

        while (true) {
            System.out.println("\nInput Mata Kuliah");
            System.out.print("Kode MK : ");
            String kode = input.nextLine();

            System.out.print("Nama MK : ");
            String namaMK = input.nextLine();

            System.out.print("SKS     : ");
            int sks = input.nextInt();
            input.nextLine(); // clear enter

            MataKuliah mk = new MataKuliah(kode, namaMK, sks);
            mhs.tambahMK(mk);

            System.out.print("Tambah MK lagi? (y/n): ");
            String lagi = input.nextLine();
            if (lagi.equalsIgnoreCase("n")) {
                break;
            }
        }

        mhs.cetakKRS();
    }
}
