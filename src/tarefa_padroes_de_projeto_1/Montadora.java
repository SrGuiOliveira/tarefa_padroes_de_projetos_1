package tarefa_padroes_de_projeto_1;

public class Montadora {
    private IFabricaDeCarro fabrica;

    public Montadora(IFabricaDeCarro fabrica) {
        this.fabrica = fabrica;
    }

    public void montarCarros() {
        Carro popular = fabrica.criarCarroPopular();
        Carro luxo = fabrica.criarCarroLuxo();

        System.out.println("Montando carro popular:");
        popular.ligarMotor();

        System.out.println("\nMontando carro de luxo:");
        luxo.ligarMotor();
    }
}
