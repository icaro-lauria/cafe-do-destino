package Model;

public class ClienteModel extends PessoaModel{

	private double saldo;
	
	public ClienteModel(String nome, String cpf) {
		super(nome, cpf);
	}
	
	public double getSaldo() {
		return this.saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

}
