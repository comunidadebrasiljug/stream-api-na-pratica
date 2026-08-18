import java.util.List;

public class ExemploAnyMatch {

    public static void main(String[] args) {

        // Pergunta:

       // "Existe pelo menos um elemento que atende à condição?"

        List<Integer> numeros = List.of(10, 20, 30, 40, 50);

        boolean existe = numeros.stream()
                .anyMatch(numero -> numero > 40);

        System.out.println(existe);
    }
}
