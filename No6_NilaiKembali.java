package TugasPraktikumPBO8;
class Nilai {
    double[] daftarNilai;

    Nilai(double[] daftarNilai) {
        this.daftarNilai = daftarNilai;
    }

    Nilai hitungRataRata() {
        double total = 0;
        for (int i = 0; i < this.daftarNilai.length; i++) {
            total += this.daftarNilai[i];
        }
        double rata = (this.daftarNilai.length > 0) ? total / this.daftarNilai.length : 0;
        double[] hasilRata = {rata};
        return new Nilai(hasilRata);
    }
}

public class No6_NilaiKembali {
    public static void main(String[] args) {
        double[] kumpulanNilai = {80, 85, 90, 75};
        Nilai data = new Nilai(kumpulanNilai);
        Nilai hasil = data.hitungRataRata();

        System.out.println("Rata-rata: " + hasil.daftarNilai[0]);
    }
}