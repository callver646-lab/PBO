import java.util.Scanner;
import java.util.InputMismatchException;

class Pengiriman {
    String nama;
    int tarif;
    int tambahan;

    public Pengiriman(String nama, int tarif, int tambahan) {
        this.nama = nama;
        this.tarif = tarif;
        this.tambahan = tambahan;
    }

    public int hitungBiaya(int berat) throws Exception {

        if (berat < 1) {
            throw new Exception("Berat minimal 1 kg.");
        }

        if (berat > 50) {
            throw new Exception("Berat tidak boleh lebih dari 50 kg.");
        }

        return (berat * tarif) + tambahan;
    }
}

class Reguler extends Pengiriman {
    public Reguler() {
        super("Reguler", 10000, 0);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat);
    }
}

class Express extends Pengiriman {
    public Express() {
        super("Express", 20000, 5000);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat);
    }
}

class ExpressPremium extends Express {
    public ExpressPremium() {
        super();
        nama = "Express Premium";
        tambahan = 15000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return (berat * tarif) + tambahan;
    }
}

public class soal3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pengiriman[] kirim = {
                new Reguler(),
                new Express(),
                new ExpressPremium()
        };

        int jumlah = 0;
        int pendapatan = 0;
        boolean ulang = true;

        while (ulang) {

            try {
                System.out.println("\n=== JASA PENGIRIMAN ===");
                System.out.println("1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");
                System.out.print("Pilih layanan : ");

                int pilih = input.nextInt();

                if (pilih == 0) {
                    ulang = false;
                    continue;
                }

                Pengiriman p = kirim[pilih - 1];

                input.nextLine();

                System.out.print("Nama pelanggan : ");
                String nama = input.nextLine();

                System.out.print("Berat barang : ");
                int berat = input.nextInt();

                int total = p.hitungBiaya(berat);

                System.out.println("\n===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + nama);
                System.out.println("Jenis layanan : " + p.nama);
                System.out.println("Berat barang : " + berat + " kg");
                System.out.println("Tarif per kg : Rp" + p.tarif);
                System.out.println("Biaya tambahan : Rp" + p.tambahan);
                System.out.println("Total biaya : Rp" + total);

                System.out.println("Transaksi berhasil.");

                jumlah++;
                pendapatan = pendapatan + total;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat.");
                System.out.println("Transaksi gagal.");
                input.nextLine();

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");

            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");

            } finally {
                System.out.println("Proses transaksi selesai.");
            }
        }

        System.out.println("\n===== LAPORAN AKHIR =====");
        System.out.println("Jumlah transaksi berhasil : " + jumlah);
        System.out.println("Total pendapatan : Rp" + pendapatan);
        System.out.println("Terima kasih.");

        input.close();
    }
}