
import java.time.LocalDate;
import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {

        Revendedora loja = new Revendedora();

        // Cadastro dos carros

        loja.adicionarCarro(new Carro(
                "Volkswagen", "Gol", "FTX2A45",
                2010, 21000,
                LocalDate.of(2025, 3, 14)
        ));

        loja.adicionarCarro(new Carro(
                "Chevrolet", "Onix", "JKM9B12",
                2015, 38000,
                LocalDate.of(2025, 11, 29)
        ));

        loja.adicionarCarro(new Carro(
                "Honda", "Civic", "LPR4C67",
                2010, 34000,
                LocalDate.of(2024, 6, 7)
        ));

        loja.adicionarCarro(new Carro(
                "Chevrolet", "Cruze", "QWE7D89",
                2019, 79000,
                LocalDate.of(2026, 1, 18)
        ));

        loja.adicionarCarro(new Carro(
                "Volkswagen", "Polo", "ZTR1F23",
                2019, 58000,
                LocalDate.of(2025, 8, 25)
        ));

        // 1. Buscar pela placa

        System.out.println("=== BUSCA POR PLACA ===");

        Carro encontrado = loja.buscarPorPlaca("FTX2A45");

        if (encontrado != null) {
            System.out.println(encontrado);
        } else {
            System.out.println("Carro não encontrado!");
        }

        // 2. Carro mais caro de determinado ano

        System.out.println("\n=== CARRO MAIS CARO ===");

        Carro caro = loja.carroMaisCaro(2019);

        if (caro != null) {
            System.out.println(caro);
        } else {
            System.out.println("Nenhum carro encontrado!");
        }

        // 3. Buscar marca e intervalo de preço

        System.out.println("\n=== BUSCA POR MARCA E PREÇO ===");

        ArrayList<Carro> lista =
                loja.buscarPorMarcaEPreco("Chevrolet", 30000, 80000);

        for (Carro carro : lista) {
            System.out.println(carro);
            System.out.println("----------------");
        }

        // 4. Calcular depreciação

        System.out.println("\n=== DEPRECIAÇÃO ===");

        try {
            Carro gol = loja.buscarPorPlaca("FTX2A45");

            double valor = gol.calcularDepreciacao(2030);

            System.out.printf("Valor do Gol em 2030: R$ %.2f%n", valor);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

