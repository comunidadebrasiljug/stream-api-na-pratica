import java.util.Arrays;
import java.util.List;

public class ExemploDeclarativoStreamAPI {

    public static void main(String[] args) {

        // EXEMPLO USANDO O DECLARATIVO COM STREAM API

        // No estilo declarativo, dizemos o que queremos obter, deixando a Stream API cuidar do processamento

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        int soma = numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println("Soma dos pares: " + soma);
    }
}
