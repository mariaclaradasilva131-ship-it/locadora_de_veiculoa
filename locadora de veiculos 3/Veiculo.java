
public abstract class Veiculo {

    private String placa;
    private String marca;
    private String modelo;
    private int ano;
    private double valorDiaria;
    private boolean disponivel;

   public double calcularValorAluguel(int dias) {
        return valorDiaria * dias;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}