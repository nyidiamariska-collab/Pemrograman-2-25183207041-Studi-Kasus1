import java.util.ArrayList;

public class MainClass {
    public static void main(String[] args) {

        ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
        ArrayList<Integer> lamaSewa = new ArrayList<>();
        ArrayList<String> keterangan = new ArrayList<>();

        // Data uji mobil
        Mobil mobil = new Mobil(
            "S 1922 HT",
            "Xpander",
            565000,
            true
        );

        // Data uji motor
        Motor motor = new Motor(
            "W 1903 NG",
            "Fazzio",
            105000
        );

        // Memasukkan objek kendaraan
        daftarKendaraan.add(mobil);
        daftarKendaraan.add(motor);

        // Memasukkan lama sewa
        lamaSewa.add(7);
        lamaSewa.add(5);

        // Memasukkan keterangan sesuai data uji
        keterangan.add("Pakai sopir");
        keterangan.add("Mendapat diskon 10%");

        double totalBiaya = 0;

        System.out.println("=== SISTEM RENTAL KENDARAAN ===");
        System.out.println();

        // Perulangan untuk menampilkan data kendaraan
        for (int i = 0; i < daftarKendaraan.size(); i++) {

            Kendaraan kendaraan = daftarKendaraan.get(i);
            int hari = lamaSewa.get(i);

            kendaraan.tampilkanInfo();

            System.out.println("Lama Sewa  : " + hari + " hari");
            System.out.println("Keterangan : " + keterangan.get(i));

            double biaya = kendaraan.hitungBiayaSewa(hari);

            System.out.printf(
                "Biaya Sewa : Rp%,.0f%n", biaya
            );

            System.out.println();

            totalBiaya += biaya;
        }

        System.out.printf(
            "Total biaya sewa : Rp%,.0f%n", totalBiaya
        );
    }
}
