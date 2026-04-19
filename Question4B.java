import java.util.Scanner;

public class Question4B {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan angka: ");
            int num = Integer.parseInt(scanner.nextLine());
            System.out.println("Angka anda: " + num);
        } catch (NumberFormatException e) {
            System.err.println("Error: Input harus berupa angka!");
        } finally {
            System.out.println("Proses input selesai.");
        }

        Object obj = "Hello Java";
        if (obj instanceof String s) { 
            System.out.println("Teks dalam uppercase: " + s.toUpperCase());
        }
    }
}