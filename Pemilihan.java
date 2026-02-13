import java.util.Scanner;

public class Pemilihan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Program Menghitung Nilai Akhir");
        System.out.println("==============================");

        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan Nilai Kuis: ");
        double kuis = input.nextDouble();

        System.out.print("Masukkan Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        double uas = input.nextDouble();
        
        if (tugas < 0 || tugas > 100 || kuis < 0 || kuis > 100 || 
            uts < 0 || uts > 100 || uas < 0 || uas > 100) {
            
            System.out.println("==============================");
            System.out.println("==============================");
            System.out.println("nilai tidak valid");
            System.out.println("==============================");
            System.out.println("==============================");
            return; 
        }

        double nilaiAkhir = (tugas * 0.2) + (kuis * 0.2) + (uts * 0.3) + (uas * 0.3);

        String grade;
        String keterangan;

        if (nilaiAkhir > 80) {
            grade = "A";
            keterangan = "SELAMAT ANDA LULUS";
        } else if (nilaiAkhir > 73) {
            grade = "B+";
            keterangan = "SELAMAT ANDA LULUS";
        } else if (nilaiAkhir > 65) {
            grade = "B";
            keterangan = "SELAMAT ANDA LULUS";
        } else if (nilaiAkhir > 60) {
            grade = "C+";
            keterangan = "SELAMAT ANDA LULUS";
        } else if (nilaiAkhir > 50) {
            grade = "C";
            keterangan = "SELAMAT ANDA LULUS";
        } else if (nilaiAkhir > 39) {
            grade = "D";
            keterangan = "ANDA TIDAK LULUS";
        } else {
            grade = "E";
            keterangan = "ANDA TIDAK LULUS";
        }

        System.out.println("==============================");
        System.out.println("==============================");
        System.out.println("nilai akhir : " + nilaiAkhir);
        System.out.println("Nilai Huruf :" + grade);
        System.out.println("==============================");
        System.out.println("==============================");
        System.out.println(keterangan);
    }
}