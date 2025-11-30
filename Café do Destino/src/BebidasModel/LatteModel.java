package BebidasModel;

public class LatteModel extends BebidaModel{
	
	public LatteModel(String nome, double valor) {
		super(nome, valor);
		// TODO Auto-generated constructor stub
	}
	public void preparar() {
		System.out.println("Vaporizando leite e adicionando ao expresso -- preparando um Latte!");
	}

}
