import java.util.Arrays;
import java.util.List;

public class ExemploMap {

    public static void main(String[] args) {

        List<String> nomes = Arrays.asList("Renato", "Maria", "João");

        List<String> nomesMaiusculos = nomes.stream()
                .map(String::toUpperCase)
                .toList();

        System.out.println(nomesMaiusculos);

        // O map() é usado quando queremos transformar cada elemento de uma Stream em outro valor.

       // pega cada elemento e transforma:

       // Renato → RENATO
       // Maria  → MARIA
       // João   → JOÃO
    }
}
