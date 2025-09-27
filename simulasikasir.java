import java.util.Scanner;

public class simulasikasir {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama Barang: ");
        String nama = input.nextLine();

        System.out.print("Jumlah Barang: ");
        int jumlah = input.nextInt();

        System.out.print("Harga Barang rp.");
        double harga = input.nextDouble();

        double total = jumlah * harga;

        System.out.println("=== STRUK BELANJA ===");
        System.out.println("Anda Membeli " + jumlah + nama);
        System.out.println("Seharga Rp" + harga);
        System.out.println("Total Belanja Rp" + total);

        input.close();
    }
}
