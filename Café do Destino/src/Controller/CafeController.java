package Controller;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import Model.ClienteModel;
import Model.PedidoModel;
import View.Main;

public class CafeController {
	
	private double caixa = 0;

	public ComandaController registrarCliente(String nome, String cpf) {
		ClienteModel cliente = new ClienteModel(nome, cpf);
		cliente.setSaldo(Main.rand.nextInt(10, 200));
		System.out.println("Cliente "+cliente.getNome() + " registrado(a)!");
		System.out.println(cliente.getNome()+" trouxe R$"+cliente.getSaldo());
		return new ComandaController(cliente);
	}	

	public void processarPedido(PedidoModel pedido, ComandaController comanda, List<PedidoModel> estoque) {
		for(int i = 0; i < estoque.size(); i++ ) { // Verificar estoque pela presença do produto
			if(pedido.getProduto() == estoque.get(i).getProduto()) {
				if(pedido.getQtd() > estoque.get(i).getQtd()) { // Verificar quantidade do produto no estoque
					System.out.println("Não é possível vender "+pedido.getProduto().getNome()+
							" ao cliente pois há "+
							(pedido.getQtd() - estoque.get(i).getQtd())+" em falta no estoque.");
				}else { // Processar o pedido caso esteja em estoque					
					double saldo = comanda.getCliente().getSaldo();
					double total = comanda.getComanda().getValorTotal() + pedido.getValorTotal();
					if(total > saldo) {
						System.out.println("Valor total maior que o saldo do cliente!");
					}else { // Pagamento realizado com sucesso
						comanda.adicionarPedido(pedido);
						estoque.get(i).setQtd(estoque.get(i).getQtd()-pedido.getQtd());
					}
				}
			}
		}

	}
	
	public boolean fecharComanda(ComandaController comanda) {
		double pagamento = comanda.pagarComanda();
		boolean comandaPaga;
		if(pagamento == -1) { // Não foi possível pagar a comanda
			comandaPaga = false;
		}else { // Comanda paga e pagamento adicionado no caixa
			comandaPaga = true;
			caixa+=pagamento;
		}
		
		return comandaPaga;
	}
	
	public void emitirRelatorio(List<PedidoModel> vendas) {
		File pasta = new File("res/relatorios");
		LocalDate dataAtual = LocalDate.now();
        File arquivo = new File("res/relatorios/"+dataAtual+".txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {
            double totalVendido = 0;
            int produtosVendidos = 0;
            bw.write("nome;qtd;valor;total");
            bw.newLine();
            
            for(int i = 0; i < vendas.size(); i++) {
                PedidoModel vendaAtual = vendas.get(i);
                totalVendido+= vendaAtual.getValorTotal();
                produtosVendidos+= vendaAtual.getQtd();
                
                String linha = vendaAtual.getProduto().getNome() + ";" +
                               vendaAtual.getQtd() + ";" +
                               vendaAtual.getProduto().getValor() + ";" +
                               vendaAtual.getValorTotal() + ";";
                
                bw.write(linha);
                bw.newLine();
            }
            bw.newLine();
            bw.write("qtd_total;total_vendido");
            bw.write(produtosVendidos+";"+totalVendido);
        } catch (IOException e) {
            e.printStackTrace();
        }
	}

	public double verificarSaldo(ClienteModel cliente) {
		return cliente.getSaldo();
	}
	
	public double getCaixa() {
		return this.caixa;
	}
	public void setCaixa(double valor) {
		this.caixa = valor;
	}
}
