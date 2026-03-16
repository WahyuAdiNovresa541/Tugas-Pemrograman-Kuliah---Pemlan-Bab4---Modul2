import java.util.Scanner;
public class userMain {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);

    App[] datauser = new App[3]; // Array simpanan data.
    datauser[0] = new App("Mariadi","3812345678",1111,500000);
    datauser[1] = new App("Sarimin","5612345678",2222,700000);
    datauser[2] = new App("Epen","7412345678",3333,1000000);

    System.out.println();
    System.out.print("Masukan nomor pelanggan : ");
    String nomor = scan.nextLine();
    
    App akun = null;
        for (int i = 0; i < datauser.length; i++) {
            if (datauser[i].getNopelanggan().equals(nomor)) {
                akun = datauser[i];
                break;
            }
        }

        if (akun == null) {
            System.out.println();
            System.out.println("Pelanggan tidak ditemukan.");
            return;
        }

        boolean login = false;
        for (int i = 1; i <= 4; i++) {
            System.out.print("Masukan PIN : ");
                int pin = scan.nextInt();

            login = akun.autentikasi(pin);

            if (login) {
                break;
            }

            System.out.println();
            System.out.println("PIN salah.");

            if (i <= 3) {
                System.out.println("Coba lagi." + "(" + i + ")");
            }
        }

        if (!login) {
            if (akun.isKeblokir()) {
                System.out.println("Akun terblokir karena 3 kali salah PIN.");
            } else {
                System.out.println("Login gagal.");
            }
        return;
        }

        System.out.println();
        System.out.println("Login Berhasil.");

        System.out.println();
        System.out.println("Haloo " + "'" + akun.getNama() + "'");
        System.out.println("Jenis Akun mu " + "'" + akun.jenisakun() + "'");

        while(true) {
            System.out.println();
            System.out.println("==== Mau ngapain hari ini?? ====");
            System.out.println("1. Top-Up");
            System.out.println("2. Pembelian");
            System.out.println("3. Cek Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu : ");
            int opsi = scan.nextInt();

            if (opsi == 1) {
                System.out.println();
                System.out.print("Masukan Jumlah Top-Up : ");
                double jumlah = scan.nextDouble();

                akun.topupsaldo(jumlah);
                
                System.out.println();
                System.out.println("Top-Up berhasil.");
                System.out.println("Sisa saldo sekarang : " + akun.getSaldo());
            }

            else if (opsi == 2) {
                System.out.println();
                System.out.print("Harga barang : ");
                double harga = scan.nextDouble();

                boolean berhasil = akun.pembelian(harga);

                if (berhasil) {
                    System.out.println();
                    System.out.println("Transaksi berhasil.");
                    System.out.println("Sisa saldo sekarang : " + akun.getSaldo());
                } else {
                    System.out.println();
                    System.out.println("Transaksi Gagal.");
                    System.out.println("Saldo simpanan tidak cukup, saldo yang dikeluarkan tidak boleh mengurangi jumlah minimal saldo 10.000.");
                }
            }

            else if (opsi == 3) {
                System.out.println("Jumlah Saldo sekarang : " + akun.getSaldo());
            }

            else if (opsi == 4) {
                System.out.println("Terima Kasih/Arigatou...");
                break;
            } else {
                System.out.println("Menu tidak tersedia.");
            }
        }
    }
}
