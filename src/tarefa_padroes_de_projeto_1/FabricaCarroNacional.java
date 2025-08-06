package tarefa_padroes_de_projeto_1;

public class FabricaCarroNacional implements IFabricaDeCarro{


	public Carro criarCarroPopular() {
		return new Gol();
	}


	public Carro criarCarroLuxo() {
		return new Palio();
	}

}
