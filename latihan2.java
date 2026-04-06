import java.util.Scanner;

public class latihan2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double makan, transport, belanja, total;
        double pMakan, pTransport, pBelanja;

        System.out.print("Masukkan Pengeluaran Makanan:");
        makan = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Transport:");
        transport = input.nextDouble();

        System.out.print("Masukkan Pengeluaran Belanja:");
        belanja = input.nextDouble();

        total = makan + transport + belanja;
        
        pMakan = (makan/total) * 100;
        pTransport = (transport/total) * 100;
        pBelanja = (belanja/total) * 100;

        System.out.println("\n=====HASIL=====");
        System.out.println("Total Pengeluaran:" + total);
        System.out.println("Presentase Makan:" + pMakan + "%");
        System.out.println("Presentase Transport:" + pTransport + "%");
        System.out.println("Presentasi Belanja:" + pBelanja + "%");


    }
    
}