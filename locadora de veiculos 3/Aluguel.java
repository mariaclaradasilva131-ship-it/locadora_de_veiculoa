import java.time.LocalDate;

public class Aluguel {

    private double valorTotal;
    private Veiculo veiculo;
    private Cliente cliente;
    private LocalDate dataInicio;
    private LocalDate dataFim;

    

    public Aluguel(double valorTotal, Veiculo veiculo, Cliente cliente, LocalDate dataInicio, LocalDate dataFim) {
        this.valorTotal = valorTotal;
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public double calcularValorFinal() {
        int dias = (int) java.time.temporal.ChronoUnit.DAYS.between(dataInicio, dataFim);
        return veiculo.calcularValorAluguel(dias);
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public double getValorTotal() {
        return valorTotal;
    }
}
