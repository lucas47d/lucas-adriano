
import java.util.ArrayList;

    public class Revendedora {

        private ArrayList<Carro> carros;

        public Revendedora() {
            carros = new ArrayList<>();
        }

        // Adicionar carro

        public void adicionarCarro(Carro carro) {
            if (carro == null) {
                throw new IllegalArgumentException("Carro inválido!");
            }

            carros.add(carro);
        }

        // Buscar carro pela placa

        public Carro buscarPorPlaca(String placa) {

            for (Carro carro : carros) {
                if (carro.getPlaca().equalsIgnoreCase(placa)) {
                    return carro;
                }
            }

            return null;
        }

        // Encontrar carro mais caro de determinado ano

        public Carro carroMaisCaro(int ano) {

            Carro maisCaro = null;

            for (Carro carro : carros) {

                if (carro.getAno() == ano) {

                    if (maisCaro == null ||
                            carro.getPreco() > maisCaro.getPreco()) {

                        maisCaro = carro;
                    }
                }
            }

            return maisCaro;
        }

        // Buscar carros por marca e intervalo de preço

        public ArrayList<Carro> buscarPorMarcaEPreco(
                String marca, double x, double y) {

            if (x > y || x < 0) {
                throw new IllegalArgumentException(
                        "Intervalo de preços inválido!"
                );
            }

            ArrayList<Carro> resultado = new ArrayList<>();

            for (Carro carro : carros) {

                if (carro.getMarca().equalsIgnoreCase(marca) &&
                        carro.getPreco() >= x &&
                        carro.getPreco() <= y) {

                    resultado.add(carro);
                }
            }

            return resultado;
        }
    }


