package controller;

import model.MahasiswaDAO;
import model.ModelMahasiswa;
import java.util.List;
import java.util.Scanner;

public class MahasiswaController {
    private MahasiswaDAO dao = new MahasiswaDAO();
    private Scanner scanner = new Scanner(System.in);

    public void tampilkanData() {
        List<ModelMahasiswa> list = dao.getAllMahasiswa();
        System.out.println("\n=== DATA MAHASISWA ===");
        if (list.isEmpty()) {
            System.out.println("Tidak ada data mahasiswa.");
        } else {
            for (ModelMahasiswa mhs : list) {
                System.out.println(mhs);
            }
        }
    }

    public void tambahData() {
        System.out.println("\n=== TAMBAH DATA ===");
        System.out.print("NPM: ");
        String npm = scanner.nextLine();
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("Semester: ");
        int semester = scanner.nextInt();
        System.out.print("IPK: ");
        float ipk = scanner.nextFloat();
        scanner.nextLine(); // consume newline
        
        dao.addMahasiswa(new ModelMahasiswa(0, npm, nama, semester, ipk));
        System.out.println("Data berhasil ditambahkan!");
    }

    public void updateData() {
        System.out.println("\n=== UPDATE DATA ===");
        System.out.print("ID yang akan diupdate: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        System.out.print("Nama baru: ");
        String nama = scanner.nextLine();
        System.out.print("Semester baru: ");
        int semester = scanner.nextInt();
        System.out.print("IPK baru: ");
        float ipk = scanner.nextFloat();
        scanner.nextLine(); // consume newline
        
        dao.updateMahasiswa(new ModelMahasiswa(id, null, nama, semester, ipk));
        System.out.println("Data berhasil diupdate!");
    }

    public void hapusData() {
        System.out.println("\n=== HAPUS DATA ===");
        System.out.print("ID yang akan dihapus: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        dao.deleteMahasiswa(id);
        System.out.println("Data berhasil dihapus!");
    }
}