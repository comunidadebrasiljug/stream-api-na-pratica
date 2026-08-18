import java.util.List;

public class ExemploReduce {

    public static void main(String[] args) {

        // O reduce() é usado quando queremos combinar vários elementos de uma Stream em um único resultado.

        List<Integer> numeros = List.of(1, 2, 3, 4, 5);

        int soma = numeros.stream()
                .reduce(0, Integer::sum);
        System.out.println("Soma: " + soma);
    }
}
