
import java.util.Scanner;

public class Pegawai_07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-"+ (i + 1));

            System.out.print("Masukkan Nama: ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari ke-"+ (j + 1) +": ");
                int jam = sc.nextInt();

                while (jam < 0 || jam > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari ke-"+ (j + 1) +": ");
                    jam = sc.nextInt();
                }
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }
        System.out.println("\n=== HASIL JAM KERJA PEGAWAI ===");

        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;

            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println("\nNama Pegawai: "+ namaPegawai[i]);
            System.out.println("Jam kerja terbanyak: "+ jamTerbanyak +" jam");
            System.out.println("Total jam kerja: "+ totalJam +" jam");
            System.out.println("Status: " + status);
        }
        int[] totalPerHari = new int[5];

        for (int j = 0; j < 5; j++) {
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari[j] += jamKerja[i][j];
            }
        }
        int hariTerbanyak = 0;

        for (int j = 1; j < 5; j++) {
            if (totalPerHari[j] > totalPerHari[hariTerbanyak]) {
                hariTerbanyak = j;
            }
        }
        System.out.println("\n=== TOTAL JAM KERJA SELURUH PEGAWAI ===");

        for (int j = 0; j < 5; j++) {
            System.out.println("Hari ke-"+ (j + 1) +": "+ totalPerHari[j] +" jam");
        }
        System.out.println("\nHari dengan total jam kerja tertinggi: Hari ke-"+ (hariTerbanyak + 1));

        System.out.println("Total jam kerja tertinggi: "+ totalPerHari[hariTerbanyak] +" jam");

        sc.close();
    }
    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbesar = jamKerja[0];

        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbesar) {
                terbesar = jamKerja[i];
            }
        }
        return terbesar;
    }
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
}
