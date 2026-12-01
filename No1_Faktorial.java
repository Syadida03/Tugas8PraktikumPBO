package TugasPraktikumPBO8;

import java.util.Scanner;

class Faktorial {
    int angka;

    Faktorial(int angka) {
        this.angka = angka;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 1; i <= this.angka; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class No1_Faktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        int n = input.nextInt();

        Faktorial f = new Faktorial(n);
        System.out.println("Hasil " + f.angka + "! = " + f.hitung());
        input.close();
    }
}