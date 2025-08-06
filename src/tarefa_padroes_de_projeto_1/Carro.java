package tarefa_padroes_de_projeto_1;

public abstract class Carro {
	private String cor;
	private String ano;
	private String cavalos;
	
	public void ligarMotor() {
		System.out.print("Com a cor " + cor + " e ano " + ano + ", o carro liga com seus " + cavalos + "cv de potência." );
	}

	protected Carro(String cor, String ano, String cavalos) {
		super();
		this.cor = cor;
		this.ano = ano;
		this.cavalos = cavalos;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getAno() {
		return ano;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String getCavalos() {
		return cavalos;
	}

	public void setCavalos(String cavalos) {
		this.cavalos = cavalos;
	}
	
}
