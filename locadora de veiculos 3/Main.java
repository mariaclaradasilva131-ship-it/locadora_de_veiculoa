
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Maria Silva", "111.222.333-44", "(86) 99999-0000", "AB123456");

        Carro carro = new Carro("PBA-1234", "Toyota", "Corolla", 2023, 180.0, 4, "Flex");
        Moto moto = new Moto("PBA-5678", "Honda", "CB500", 2022, 90.0, 500);
        CarroEletrico carroEletrico = new CarroEletrico("PBA-9999", "Tesla", "Model 3", 2024, 350.0, 4);

        Aluguel aluguelCarro = new Aluguel(carro, cliente, LocalDate.now(), 5);
        Aluguel aluguelMoto = new Aluguel(moto, cliente, LocalDate.now(), 3);
        Aluguel aluguelEletrico = new Aluguel(carroEletrico, cliente, LocalDate.now(), 2);

        System.out.printf("Aluguel do carro: R$ %.2f%n", aluguelCarro.getValorTotal());
        System.out.printf("Aluguel da moto (com acréscimo por cilindrada): R$ %.2f%n", aluguelMoto.getValorTotal());
        System.out.printf("Aluguel do carro elétrico: R$ %.2f%n", aluguelEletrico.getValorTotal());

        carroEletrico.setNivelBateria(20);
        System.out.println("Nível de bateria antes de carregar: " + carroEletrico.getNivelBateria() + "%");
        carroEletrico.carregarBateria();
        System.out.println("Nível de bateria depois de carregar: " + carroEletrico.getNivelBateria() + "%");
    }
}