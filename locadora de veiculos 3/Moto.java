
public class Moto extends Veiculo {

    private int cilindradas;


    @Override
    public double calcularValorAluguel(int dias) {
        double valor = getValorDiaria() * dias;
        if (cilindradas > 300) {
            valor *= 1.10;
        }
        return valor;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }
}