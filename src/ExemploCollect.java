import java.util.Arrays;
import java.util.List;

public class ExemploCollect {

    public static void main(String[] args) {

        // Ele permite acumular os elementos da Stream em diferentes estruturas ou resultados.

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> resultado = numeros.stream()
                .filter(numero -> numero > 3)
                .toList();
        System.out.println(resultado);
    }
}
