package Model;

public class PedidoModel {
	
	ProdutoModel produto;
	private int quantidade;
	
	public PedidoModel(ProdutoModel produto, int quantidade) {
		this.produto = produto;
		this.quantidade = quantidade;
	}
	
	public int getQtd() {
		return this.quantidade;
	}
	public void setQtd(int qtd) {
		this.quantidade = qtd;
	}	
	public double getValorTotal() {
		return produto.getValor()*quantidade;
	}
	
	public ProdutoModel getProduto() {
		return this.produto;
	}

}
