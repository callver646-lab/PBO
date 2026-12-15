import java.util.Scanner;
import java.util.InputMismatchException;

class kendaraan {
    String jenis;
    int tarif;

    public kendaraan(String jenis, int tarif) {
        this.jenis = jenis;
        this.tarif = tarif;
    }

    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Motor extends kendaraan {
    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Mobil extends kendaraan {
    public Mobil() {
        super("Mobil", 5000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Bus extends kendaraan {
    public Bus() {
        super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

public class soal2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean ulang = true;

        while (ulang) {

            try {
                System.out.println("\n=== PROGRAM PARKIR ===");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Pilih kendaraan : ");

                int pilih = input.nextInt();

                if (pilih < 1 || pilih > 3) {
                    throw new IllegalArgumentException("Pilihan tidak tersedia");
                }

                System.out.print("Lama parkir (jam) : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0");
                }

                kendaraan k;

                if (pilih == 1) {
                    k = new Motor();
                } else if (pilih == 2) {
                    k = new Mobil();
                } else {
                    k = new Bus();
                }

                int total = k.hitungBiaya(jam);

                System.out.println("\n=== STRUK PARKIR ===");
                System.out.println("Jenis kendaraan : " + k.jenis);
                System.out.println("Tarif per jam : Rp" + k.tarif);
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + total);

                ulang = false;

            } catch (InputMismatchException e) {
                System.out.println("input harus berupa angka");
                input.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                input.nextLine();

            } finally {
                System.out.println("proses pengecekan parkir selesai");
            }

            if (ulang) {
                System.out.println("Silakan masukan kembali");
            }
        }
         input.close();
    }
}