import java.util.Scanner;

public class latihan3{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double makan, transport, belanja;
        double total, diskon, bayar;

        System.out.print("Masukkan Pengeluaran Makan:");
        makan = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Transport:");
        transport = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Belanja:");
        belanja = input.nextDouble();

        total = makan + transport + belanja;
        diskon = total * 10/100;
        bayar = total - diskon;

        System.out.println("\n=====HASIL=====");
        System.out.println("Total Sebelum Diskon:" + total);
        System.out.println("Diskon(10%):" + diskon);
        System.out.println("Total Setelah Diskon:" + bayar);

    }
}