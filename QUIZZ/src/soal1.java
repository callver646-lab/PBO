import java.util.Scanner;
import java.util.InputMismatchException;

class Hewan {
    public void suara() {
        System.out.println("Hewan mengeluarkan suara");
    }
}

class Kucing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Meong meong");
    }
}
class Anjing extends Hewan {
    @Override
    public void suara() {
        System.out.println("Guk guk");
    }
}

public class soal1 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("Masukkan pilihan : ");

            try {
            int pilih = input.nextInt();

            Hewan h;

            if (pilih == 1) {
                h = new Kucing();
                System.out.println("Hewan yang dipilih : Kucing");

            } else if (pilih == 2) {
                h = new Anjing();
                System.out.println("Hewan yang dipilih : Anjing");

            } else {
                System.out.println("Pilihan hewan tidak tersedia");
                input.close();
                return;
            }

            System.out.print("Suara hewan : ");
            h.suara();

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka");
        }

        input.close();
    }
}