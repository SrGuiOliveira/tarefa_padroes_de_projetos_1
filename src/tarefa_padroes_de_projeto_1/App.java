package tarefa_padroes_de_projeto_1;

public class App {
    public static void main(String[] args) {
        IFabricaDeCarro fabricaNacional = new FabricaCarroNacional();
        IFabricaDeCarro fabricaImportada = new FabricaCarroImportado();

        Montadora montadoraNacional = new Montadora(fabricaNacional);
        Montadora montadoraImportada = new Montadora(fabricaImportada);

        System.out.println("=== Montadora Nacional ===");
        montadoraNacional.montarCarros();

        System.out.println("\n=== Montadora Importada ===");
        montadoraImportada.montarCarros();
    }

}
