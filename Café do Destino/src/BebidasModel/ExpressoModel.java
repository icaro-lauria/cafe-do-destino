package BebidasModel;

public class ExpressoModel extends BebidaModel{

	public ExpressoModel(String nome, double valor) {
		super(nome, valor);
		// TODO Auto-generated constructor stub
	}
	
	public void preparar() {
		System.out.println("Extraindo um espresso forte e aromático!");
	}
	
}
