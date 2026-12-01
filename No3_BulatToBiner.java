package TugasPraktikumPBO8;

import java.util.Scanner;

class KonversiBiner {
    int desimal;

    KonversiBiner(int desimal) {
        this.desimal = desimal;
    }

    String keBiner() {
        if (this.desimal == 0) {
            return "0";
        }
        int temp = Math.abs(this.desimal);
        String hasil = "";
        while (temp > 0) {
            hasil = (temp % 2) + hasil;
            temp /= 2;
        }
        return (this.desimal < 0) ? "-" + hasil : hasil;
    }
}

public class No3_BulatToBiner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int angka = input.nextInt();

        KonversiBiner kb = new KonversiBiner(angka);
        System.out.println("Biner dari " + kb.desimal + " = " + kb.keBiner());
        input.close();
    }
}