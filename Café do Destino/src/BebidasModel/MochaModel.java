package BebidasModel;

public class MochaModel extends BebidaModel{

	public MochaModel(String nome, double valor) {
		super(nome, valor);
		// TODO Auto-generated constructor stub
	}
	
	public void preparar() {
		System.out.println("Misturando café, leite vaporizado e chocolate - preparando um Mocha!");
	}

}
