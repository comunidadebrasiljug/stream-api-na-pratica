import java.util.Arrays;
import java.util.List;

public class ExemploDistinct {

    public static void main(String[] args) {

        // Usado para remover elementos duplicados.

        List<Integer> numeros = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);

        List<Integer> resultado = numeros.stream()
                .distinct()
                .toList();
        System.out.println();
        System.out.println(resultado);
    }
}
