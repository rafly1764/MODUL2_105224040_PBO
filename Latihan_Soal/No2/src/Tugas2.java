import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan suhu dalam Celcius: ");
        double celcius = input.nextDouble();
        double fahrenheit = (9.0/5.0) * celcius + 32;
        double kelvin = celcius + 273.15;
        double reamur = (4.0/5.0) * celcius;
        System.out.printf("Fahrenheit: %.2f", fahrenheit);
        System.out.printf("\nKelvin: %.2f", kelvin);
        System.out.printf("\nReamur: %.2f", reamur);

        input.close();
    }
}