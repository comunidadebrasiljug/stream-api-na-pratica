import java.util.Arrays;
import java.util.List;

public class ExemploToList {

    // É a forma mais simples de transformar uma Stream em uma List.

    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        List<Integer> pares = numeros.stream()
                .filter(numero -> numero % 2 == 0)
                .toList();
        System.out.println(pares);
    }
}
