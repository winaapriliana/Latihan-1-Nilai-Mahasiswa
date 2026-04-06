package Latihan;

import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float makan, transport, belanja;
        float total, diskon, totalSetelahDiskon;
        float persenDiskon = 10;

        // S1 - Input
        System.out.print("Masukkan pengeluaran makan     : ");
        makan = input.nextFloat();
        System.out.print("Masukkan pengeluaran transport : ");
        transport = input.nextFloat();
        System.out.print("Masukkan pengeluaran belanja   : ");
        belanja = input.nextFloat();

        // P1 - Proses
        total             = makan + transport + belanja;
        diskon            = total * persenDiskon / 100;
        totalSetelahDiskon = total - diskon;

        // S2 - Output
        System.out.println("\n===== Rincian Pengeluaran =====");
        System.out.println("Makan          : Rp " + makan);
        System.out.println("Transport      : Rp " + transport);
        System.out.println("Belanja        : Rp " + belanja);
        System.out.println("-------------------------------");
        System.out.println("1. Total sebelum diskon : Rp " + total);
        System.out.println("2. Besar diskon (10%)   : Rp " + diskon);
        System.out.println("3. Total setelah diskon : Rp " + totalSetelahDiskon);
    }
}