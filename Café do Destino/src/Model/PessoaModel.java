package Model;

public class PessoaModel {

	protected String nome;
	protected String cpf;
	
	public PessoaModel(String nome, String cpf) {
		this.nome = nome;
		this.cpf = cpf;
	}
	
	public String getNome() {
		return this.nome;
	}
	public String getCpf() {
		return this.cpf;
	}
}
