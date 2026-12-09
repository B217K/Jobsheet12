
import java.util.Scanner;

public class NilaiMhs07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;

        String tambah;

        do {
            System.out.println("\n=== DATA MAHASISWA ===");
            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis;
            do {
                System.out.print("Nilai Kuis (0-100): ");
                kuis = sc.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid, ulangi!");
                }
            } while (uas < 0 || uas > 100);

            double[] tugas = new double[5];
            double totalTugas = 0;

            for (int i = 0; i < 5; i++) {
                do {
                    System.out.print("Nilai Tugas ke-"+ (i + 1) +" (0-100): ");
                    tugas[i] = sc.nextDouble();

                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid, ulangi!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);

                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / 5;
            double NA = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(NA);

            System.out.println("\n=== HASIL NILAI MAHASISWA ===");
            System.out.println("Nama: "+ nama);
            System.out.println("Rata-rata Tugas: "+ rataTugas);
            System.out.println("Nilai Akhir: "+ NA);
            System.out.println("Status: "+ status);
            jumlahMahasiswa++;

            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            sc.nextLine();
            System.out.print("\nTambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();

        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP NILAI MAHASISWA ===");
        System.out.println("Jumlah mahasiswa: "+ jumlahMahasiswa);
        System.out.println("Jumlah lulus: "+ jumlahLulus);
        System.out.println("Jumlah tidak lulus: "+ jumlahTidakLulus);
        sc.close();
    }
    public static double hitungNilaiAkhir(
            double kuis, double uts, double uas, double rataTugas) {

        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }
    public static String tentukanStatus(double NA) {
        if (NA > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}
