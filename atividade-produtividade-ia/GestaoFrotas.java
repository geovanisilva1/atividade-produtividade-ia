import java.util.Comparator;
import java.util.List;

public class GestaoFrotas {

    public static void main(String[] args) {
        List<Motorista> motoristas = getMotoristasDaEmpresa();

        List<Motorista> habilitados = motoristas.stream()
                .filter(Motorista::isCnhAtiva)
                .sorted(Comparator.comparingInt(Motorista::getAnosEmpresa))
                .toList();

        habilitados.forEach(System.out::println);
    }

    private static List<Motorista> getMotoristasDaEmpresa() {
        return List.of(
                new Motorista("Carlos", true, 5),
                new Motorista("Ana", true, 2),
                new Motorista("Bruno", false, 8),
                new Motorista("Mariana", true, 10)
        );
    }

    public record Motorista(String nome, boolean cnhAtiva, int anosEmpresa) {
        public boolean isCnhAtiva() {
            return cnhAtiva;
        }

        public int getAnosEmpresa() {
            return anosEmpresa;
        }
    }
}
