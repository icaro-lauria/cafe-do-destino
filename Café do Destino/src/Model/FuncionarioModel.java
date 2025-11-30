package Model;

public class FuncionarioModel extends PessoaModel{

	private double salario;
	public FuncionarioModel(String nome, String cpf, double salario) {
		super(nome, cpf);
		this.salario = salario;
	}
	
	public double getSalario() {
		return this.salario;
	}

}
