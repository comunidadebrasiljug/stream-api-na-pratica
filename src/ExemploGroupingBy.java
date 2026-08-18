import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ExemploGroupingBy {

    public static void main(String[] args) {

        List<Pessoa> pessoas = List.of(
                new Pessoa("Ana", "Recife"),
                new Pessoa("João", "João Pessoa"),
                new Pessoa("Maria", "Recife"),
                new Pessoa("Carlos", "João Pessoa"),
                new Pessoa("Pedro", "Natal")

                // Queremos agrupar as pessoas por cidade

        );

        Map<String, List<Pessoa>> pessoasPorCidade = pessoas.stream()
                .collect(Collectors.groupingBy(Pessoa::getCidade));
        System.out.println(pessoasPorCidade);

        // Estamos dizendo:

       // "Pegue as pessoas e agrupe-as utilizando a cidade como chave."
    }
}
