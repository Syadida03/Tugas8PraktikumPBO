package TugasPraktikumPBO8;

class Barisan {
    int[] angka;

    Barisan(int jumlahData) {
        this.angka = new int[jumlahData];
    }

    void buatBarisan(Barisan b, int awal) {
        int nilai = awal;
        for (int i = 0; i < b.angka.length; i++) {
            b.angka[i] = nilai;
            nilai *= 2;
        }
    }

    void tampilkan() {
        System.out.print("{");
        for (int i = 0; i < this.angka.length; i++) {
            System.out.print(this.angka[i]);
            if (i < this.angka.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}

public class No7_PassByReference {
    public static void main(String[] args) {
        Barisan barisan = new Barisan(5);
        barisan.buatBarisan(barisan, 6);
        barisan.tampilkan();
    }
}