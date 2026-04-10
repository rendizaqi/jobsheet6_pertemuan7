public class Mahasiswa18 {
    String nim;
    String nama;
    String kelas;
    double ipk;

    Mahasiswa18() {
    }

    Mahasiswa18(String nim, String nama, String kls, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.kelas = kls;
        this.ipk = ipk;
    }

    void tampilInformasi() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Kelas: " + kelas);
        System.out.println("IPK: " + ipk);
    }
}