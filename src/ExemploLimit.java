import java.util.Arrays;
import java.util.List;

public class ExemploLimit {

    public static void main(String[] args) {

        // Usado para limitar a quantidade de elementos da Stream.

        List<Integer> numeros = Arrays.asList(10, 20, 30, 40, 50);

        List<Integer> resultado = numeros.stream()
                .limit(3)
                .toList();
        System.out.println(resultado);
    }
}
