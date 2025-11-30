package Controller;

import Model.ProdutoModel;

public class ProdutoController {

	private ProdutoModel produto;
	private int quantidade;
	
	public ProdutoController(ProdutoModel produto, int quantidade){
		this.produto = produto;
		this.quantidade = quantidade;
	}
	
	public int getQtd() {
		return this.quantidade;
	}
	public void setQtd(int quantidade) {
		this.quantidade = quantidade;
	}
	public ProdutoModel getProduto() {
		return this.produto;
	}
}
