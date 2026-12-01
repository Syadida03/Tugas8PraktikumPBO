package TugasPraktikumPBO8;

class Bidang {
    double panjang, lebar;

    Bidang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double luas() {
        return this.panjang * this.lebar;
    }

    double luasHitam(Bidang bidangPutih) {
        return this.luas() - bidangPutih.luas();
    }
}

public class No5_LuasBidang {
    public static void main(String[] args) {
        Bidang bidangHitam = new Bidang(10, 5);
        Bidang bidangPutih = new Bidang(8, 4);

        System.out.println("Luas bidang hitam: " + bidangHitam.luasHitam(bidangPutih));
    }
}