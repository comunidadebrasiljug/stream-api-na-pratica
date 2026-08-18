import java.util.Arrays;
import java.util.List;

public class ExemploSorted {

    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(5, 2, 8, 1, 3);

        List<Integer> resultado = numeros.stream()
                .sorted()
                .toList();
        System.out.println(resultado);
    }
}
