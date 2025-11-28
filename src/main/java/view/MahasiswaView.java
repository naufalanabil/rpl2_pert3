package view;

import controller.MahasiswaController;
import java.util.Scanner;

public class MahasiswaView {
    private MahasiswaController controller = new MahasiswaController();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== MENU MAHASISWA ===");
            System.out.println("1. Lihat Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Ubah Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (pilihan) {
                case 1:
                    controller.tampilkanData();
                    break;
                case 2:
                    controller.tambahData();
                    break;
                case 3:
                    controller.updateData();
                    break;
                case 4:
                    controller.hapusData();
                    break;
                case 5:
                    System.out.println("Terima kasih! Program selesai.");
                    return;
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
            }
        }
    }
    
    public static void main(String[] args) {
        MahasiswaView view = new MahasiswaView();
        view.showMenu();
    }
}