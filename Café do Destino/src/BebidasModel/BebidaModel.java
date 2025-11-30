package BebidasModel;

import Model.ProdutoModel;

public class BebidaModel extends ProdutoModel{	
	
	
	public BebidaModel(String nome, double valor) {
		super(nome, valor);
		// TODO Auto-generated constructor stub
	}

	public void preparar() {
		System.out.println("Preparando uma bebida...");
	}

}
