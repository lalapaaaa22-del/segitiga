import java.util.Scanner;

public class segitiga {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double alas, tinggi, sisi1, sisi2, sisi3;
        double luas, keliling;

        // Meminta input alas dan tinggi untuk menghitung luas
        System.out.println("Masukkan alas segitiga:");
        alas = scanner.nextDouble();
        System.out.println("Masukkan tinggi segitiga:");
        tinggi = scanner.nextDouble();
        
        // Meminta input ketiga sisi untuk menghitung keliling
        System.out.println("Masukkan panjang sisi pertama:");
        sisi1 = scanner.nextDouble();
        System.out.println("Masukkan panjang sisi kedua:");
        sisi2 = scanner.nextDouble();
        System.out.println("Masukkan panjang sisi ketiga:");
        sisi3 = scanner.nextDouble();

        // Menghitung luas segitiga
        luas = 0.5 * alas * tinggi;

        // Menghitung keliling segitiga
        keliling = sisi1 + sisi2 + sisi3;

        // Menampilkan hasil
        System.out.println("Luas segitiga adalah: " + luas);
        System.out.println("Keliling segitiga adalah: " + keliling);


    }
