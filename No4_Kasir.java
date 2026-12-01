package TugasPraktikumPBO8;

class Kasir {
    double hargaBarang;
    int jumlahBarang;
    double diskon;

    Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    double totalHarga() {
        double subtotal = this.hargaBarang * this.jumlahBarang;
        return subtotal - (subtotal * (this.diskon / 100.0));
    }

    void info() {
        System.out.println("Harga: " + this.hargaBarang + " | Jumlah: " + this.jumlahBarang + " | Diskon: " + this.diskon + "%");
        System.out.println("Total Bayar: " + totalHarga());
    }
}

public class No4_Kasir {
    public static void main(String[] args) {
        Kasir k1 = new Kasir(10000);
        k1.info();
        System.out.println("------------------------");

        Kasir k2 = new Kasir(10000, 3);
        k2.info();
        System.out.println("------------------------");

        Kasir k3 = new Kasir(10000, 3, 15);
        k3.info();
    }
}