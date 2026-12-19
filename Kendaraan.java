public abstract class Kendaraan {
    private String platNomor;
    private String merk;
    private double tarifPerHari;

    public Kendaraan(String platNomor, String merk, double tarifPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.tarifPerHari = tarifPerHari;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    public void tampilkanInfo() {
        System.out.println("Merk       : " + merk);
        System.out.println("Plat Nomor : " + platNomor);
        System.out.println("Tarif/Hari : Rp" + String.format("%,.0f", tarifPerHari));
    }

    public abstract double hitungBiayaSewa(int hari);
}
