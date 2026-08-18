import java.util.Arrays;
import java.util.List;

public class ExemploImperativo {
    public static void main(String[] args) {

        // EXEMPLO USANDO O ESTILO IMPERATIVO

        // No estilo imperativo, você diz como o programa deve fazer:

        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6);

        int soma = 0;

        for (Integer numero : numeros) {
            if(numero % 2 == 0){
                soma += numero;
            }
        }
        System.out.println("Soma dos pares: " + soma);

        // Aqui estamos controlando o passo a passo:

        // 1. Percorrer a lista
        // 2. Verificar se o número é par
        // 3. Somar o número
        // 4. Armazenar o resultado

    }
}