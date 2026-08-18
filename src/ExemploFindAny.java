import java.util.List;

public class ExemploFindAny {

    public static void main(String[] args) {

        // Retorna qualquer elemento que atenda à condição.

        List<Integer> numeros = List.of(10, 20, 30, 40, 50);

        Integer resultado = numeros.stream()
                .filter(numero -> numero > 25)
                .findAny()
                .orElse(0);

        System.out.println(resultado);
    }
}
