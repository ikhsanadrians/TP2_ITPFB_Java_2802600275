import java.util.Arrays;
import java.util.List;

sealed class Shape permits Circle, Square {}

final class Circle extends Shape {}
final class Square extends Shape {}

public class Question5B {
    public static void main(String[] args) {

        List<String> names = Arrays.asList("Andi", "Budi", "Caca");
        names.forEach(n -> System.out.println("- " + n));

        String secret = "123456";
        System.out.println("Secret: " + secret);
    }
}