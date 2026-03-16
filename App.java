/* Wahyu Adi Novresa - 255150707111003 */
public class App {
private String nama;
private String nopelanggan;
private int pin;
private double saldo;
private int gagallogin;
private boolean keblokir;

public App(String nama, String nopelanggan, int pin, double saldo) { // Constructor 4 parameter.
        this.nama = nama;
        this.nopelanggan = nopelanggan;
        this.pin = pin;
        this.saldo = saldo;
        this.gagallogin = 0;
        this.keblokir = false;
    }

    public String getNama() {
        return nama;
    }

    public String getNopelanggan() {
        return nopelanggan;
    }

    public int getPin() {
        return pin;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getGagalLogin() {
        return gagallogin;
    }

    public boolean isKeblokir() {
        return keblokir;
    }

    public boolean autentikasi(int masukpin) {
    if(keblokir){ 
        return false;
    }

    
    if (masukpin == pin) {
        gagallogin = 0;
        return true;
    } else {
        gagallogin++;
        
        if(gagallogin >= 3) { // Jika akan gagal sebanyak 3 kali maka akan terblokir dan keluar aplikasi.
            keblokir = true;
        }
        return false;
        }
    }

    public void topupsaldo(double jumlah) {
        saldo = saldo + jumlah; // Saldo akan bertambah jika sudah di top-tup
    }

    public boolean pembelian(double harga) {
        double cashback = hitungcashback(harga);
        double saldosetelah = saldo - harga; // Pengurangan saldo dengan harga yang diminta.

        if (saldosetelah < 10000) { // Batasan untuk minimal saldo.
            return false;
        }
        
        saldo = saldosetelah + cashback; // Saldo setelah cashback sesuai jenis akun.
            return true;
    }

    public String jenisakun() {
        String kode = nopelanggan.substring(0, 2);
        
        if(kode.equals("38")){ // Pengecekan 2 angka awal.
            return "Silver";
        }
        
        if(kode.equals("56")){
            return "Gold";
        }

        return "Platinum";
    }

    public double hitungcashback(double harga) {
    String jenis = jenisakun();

    if(jenis.equals("Silver")) {
        if (harga > 1000000) {
            return harga * 0.05; // Belanja diatas 1Jt dapet Cashback 5 persen.
            }
        return 0; // Belanja dibawah ndak dapet Cashback.
        }

    if(jenis.equals("Gold")) {
        if (harga > 1000000) {
        return harga * 0.07; // Belanja diatas 1Jt dapet Cashback 7 persen
            }
        return 0.02; // Belanja dibawah 1Jt dapet Cashback 2 persen
        }

    if(jenis.equals("Platinum")) {
        if (harga > 1000000) {
            return harga * 0.10; // Belanja diatas 1Jt dapet Cashback 10 persen
            }
        return 0.05; // Belanja dibawah 1Jt dapet Cashback 5 persen
        }
    return 0; // Mengembalikan nilai menjadi semula, atau 0.
    }
}
