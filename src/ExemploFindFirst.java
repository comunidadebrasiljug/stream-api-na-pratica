import java.util.List;

public class ExemploFindFirst {

    public static void main(String[] args) {

        // Retorna o primeiro elemento da Stream.

        List<Integer> numeros = List.of(10, 20, 30, 40, 50);

        Integer resultado = numeros.stream()
                .filter(numero -> numero > 25)
                .findFirst()
                .orElse(0);
        System.out.println(resultado);
    }
}
