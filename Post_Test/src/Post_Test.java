import java.util.Scanner;

public class Post_Test {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("=== SISTEM PAYROLL PERUSAHAAN ===");
        System.out.print("Nama Karyawan : ");
        String nama = input.nextLine();
        System.out.print("Gaji Pokok (Rp) : ");
        double gajiPokok = input.nextDouble();
        System.out.print("Jumlah Jam Lembur : ");
        int jamLembur = input.nextInt();

        double upahLembur = gajiPokok / 173;
        double totalLembur = jamLembur * upahLembur;
        double gajiKotor = gajiPokok + totalLembur;
        double pajak = 0.05 * gajiKotor;
        double bpjs = 0.01 * gajiPokok;
        double gajiBersih = gajiKotor - pajak - bpjs;

        System.out.println("\n=== SLIP GAJI ===");
        System.out.println("Karyawan : " + nama);
        System.out.println("Upah Lembur/Jam : Rp " + upahLembur);
        System.out.println("Total Uang Lembur : Rp " + totalLembur);
        System.out.println("Gaji Bruto : Rp " + gajiKotor);
        System.out.println("---------------------------------");
        System.out.println("Potongan Pajak : Rp " + pajak);
        System.out.println("Potongan BPJS : Rp " + bpjs);
        System.out.println("---------------------------------");
        System.out.println("GAJI BERSIH : Rp " + gajiBersih);
        System.out.println("=================================");

        input.close();
    }
}