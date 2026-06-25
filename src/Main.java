import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        List<String> nomes = Arrays.asList(
                "Ana",
                "Bruno",
                "Carlos",
                "Amanda",
                "Beatriz"
        );

        // Interface funcional instanciada com lambda
        FiltroNome filtro = nome -> nome.startsWith("A");

        // Usando stream + lambda
        List<String> filtrados = nomes.stream()
                .filter(nome -> filtro.testar(nome))
                .collect(Collectors.toList());

        // Exibindo resultado
        System.out.println("Nomes que começam com A:");
        filtrados.forEach(System.out::println);
    }
}