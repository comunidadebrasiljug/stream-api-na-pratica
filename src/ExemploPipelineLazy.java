import java.util.Arrays;
import java.util.List;

public class ExemploPipelineLazy {

    public static void main(String[] args) {

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5);

        numeros.stream()
                .filter(numero -> {
                    System.out.println("Filtrando " + numero);
                    return numero % 2 == 0;
                })
                .map(numero -> {
                    System.out.println("Mapeando " + numero);
                    return numero * 10;
                });
        System.out.println("Fim");

        // Resultado:

        // Fim!

        // Nada do filter() ou map() foi executado!

        // Porquê?

        // Porque filter() e map() são operações intermediárias. Elas são lazy.


    }
}
