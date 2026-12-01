package TugasPraktikumPBO8;
import java.util.Scanner;
class Pangkat {
    int bilangan, pangkat;

    Pangkat(int bilangan, int pangkat) {
        this.bilangan = bilangan;
        this.pangkat = pangkat;
    }

    double hitung() {
        double hasil = 1;
        int batas = Math.abs(this.pangkat);
        for (int i = 0; i < batas; i++) {
            hasil *= this.bilangan;
        }
        if (this.pangkat < 0) {
            hasil = 1.0 / hasil;
        }
        return hasil;
    }
}

public class No2_NilaiPangkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int b = input.nextInt();
        System.out.print("Masukkan pangkat: ");
        int p = input.nextInt();

        Pangkat pkt = new Pangkat(b, p);
        System.out.println("Hasil " + pkt.bilangan + "^" + pkt.pangkat + " = " + pkt.hitung());
        input.close();
    }
}