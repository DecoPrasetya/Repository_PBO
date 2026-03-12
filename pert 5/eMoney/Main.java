import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean lanjut = true;
        eWallet dompetSaya = new eWallet();

        while (lanjut) {
            System.out.println("selamat datang di ovo!!!!");
            System.out.println("pilih menu anda");
            System.out.println("1. liat saldo");
            System.out.println("2. tambah saldo");
            System.out.println("3. kurangi saldo");

            
            int input = sc.nextInt();

            switch (input) {
                case 1:
                    int saldoSaya = dompetSaya.cekSaldo();
                    System.out.println("saldo saya adalah : " + saldoSaya + ", saya sangat kaya!");
                    break;
                case 2:
                    System.out.println("masukkan nominal yang ingin ditambahkan : ");
                    int saldoYangInginDitambah = sc.nextInt();
                    dompetSaya.topup(saldoYangInginDitambah);
                    int currentSaldo = dompetSaya.cekSaldo();
                    System.out.println("saldo sudah masuk : " + currentSaldo);
                    break;
                case 3:
                    System.out.println("masukkan nominal yang ingin dikurangi : ");
                    int saldoYangInginDikurangi = sc.nextInt();
                    dompetSaya.tuku(saldoYangInginDikurangi);
                    System.out.println("saldo sudah dikurangi");
                    break;
                default:
                    System.out.println("masukan nominal yang benar!");
                    lanjut = false;
                    break;
            }
        }
        System.out.println("terimakasih");
    }

}
