package Latihan;

import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        float makan, transport, belanja, total;
        float persen_makan, persen_transport, persen_belanja;

        // S1 - Input
        System.out.print("Masukkan pengeluaran makan     : ");
        makan = input.nextFloat();
        System.out.print("Masukkan pengeluaran transport : ");
        transport = input.nextFloat();
        System.out.print("Masukkan pengeluaran belanja   : ");
        belanja = input.nextFloat();

        // P1 - Proses
        total           = makan + transport + belanja;
        persen_makan     = (makan     / total) * 100;
        persen_transport = (transport / total) * 100;
        persen_belanja   = (belanja   / total) * 100;

        // S2 - Output
        System.out.println("\n===== Persentase Pengeluaran =====");
        System.out.println("Total Pengeluaran : " + total);
        System.out.printf("Makan      = (%.0f / %.0f) x 100 = %.1f%%%n", makan, total, persen_makan);
        System.out.printf("Transport  = (%.0f / %.0f) x 100 = %.1f%%%n", transport, total, persen_transport);
        System.out.printf("Belanja    = (%.0f / %.0f) x 100 = %.1f%%%n", belanja, total, persen_belanja);
    }
}