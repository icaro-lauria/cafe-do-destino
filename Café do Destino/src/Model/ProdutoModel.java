package Model;

public class ProdutoModel {
	
	private String    nome;
	private double   valor;
	
	public ProdutoModel() {}
	
	public ProdutoModel(String nome, double valor) {
		this.nome = nome;
		this.valor = valor;
	}
	
	public String getNome() {
		return this.nome;
	}
	public double getValor() {
		return this.valor;
	}
	
	public void preparar() {}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}
}
