package tarefa_padroes_de_projeto_1;

public class FabricaCarroImportado implements IFabricaDeCarro{

	public Carro criarCarroPopular() {
		return new Mustang();
	}

	public Carro criarCarroLuxo() {
		return new Bmw();
	}

}
