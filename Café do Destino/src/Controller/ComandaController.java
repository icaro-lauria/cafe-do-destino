package Controller;

import Model.ClienteModel;
import Model.ComandaModel;
import Model.PedidoModel;

public class ComandaController {
	
	private ComandaModel comanda;
	private ClienteModel cliente;
	
	public ComandaController(ClienteModel cliente) {
		comanda = new ComandaModel();
		this.cliente = cliente;
	}
	
	public void adicionarPedido(PedidoModel pedido) {
		int i;
		for(i = 0; i >= 0 && i < comanda.getPedidos().size(); i++) {
			PedidoModel pedidoChecado = comanda.getPedidos().get(i);
			if(pedidoChecado.getProduto().getNome() == pedido.getProduto().getNome()) {
				if(pedidoChecado.getProduto().getValor() == pedido.getProduto().getValor()) {
					this.somarPedido(pedidoChecado, pedido);
					i=-2;
				}
			}
		}
		if(i == comanda.getPedidos().size()) comanda.getPedidos().add(pedido);
	}
	
	public double pagarComanda() { // Retorna -1 se não puder ser paga. Caso possa, retorna o valor pago.
		double pagamento = cliente.getSaldo();
		double valorPagar = comanda.getValorTotal();
		System.out.println("O valor da comanda é: "+valorPagar);
		if(pagamento < comanda.getValorTotal()) {
			System.out.println("Valor insuficiente, faltam R$"+(valorPagar-pagamento));
			return -1;
		}else {
			if(pagamento > valorPagar) {
				System.out.println("Comanda paga! R$"+(pagamento-valorPagar)+" de troco!");
			}else {
				System.out.println("Comanda paga!");
			}
			cliente.setSaldo(cliente.getSaldo() - pagamento);
			return comanda.getValorTotal();
		}
	}
	
	public void somarPedido(PedidoModel principal, PedidoModel secundario) {
		principal.setQtd(principal.getQtd()+secundario.getQtd());
	}
	
	public void exibirComanda() {
		System.out.println("Cliente: "+cliente.getNome()+" R$"+cliente.getSaldo());
		for(int i = 0; i < comanda.getPedidos().size(); i++) {
			PedidoModel atual = comanda.getPedidos().get(i);
			System.out.println("("+i+") "+atual.getProduto().getNome()+" Qtd."+atual.getQtd()
			+"   Total: "+atual.getValorTotal());
		}
		System.out.println();
		System.out.println("Valor total: "+comanda.getValorTotal());
		System.out.println("---/---/---");
	}
	
	public ComandaModel getComanda() {
		return this.comanda;
	}
	
	public ClienteModel getCliente() {
		return this.cliente;
	}
	public void setCliente(ClienteModel cliente) {
		this.cliente = cliente;
	}

}
