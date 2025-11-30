package Model;

import java.util.ArrayList;
import java.util.List;

public class ComandaModel {


	private List<PedidoModel> pedidos = new ArrayList<PedidoModel>();
	
	public ComandaModel() {}
	
	public List<PedidoModel> getPedidos() {
		return this.pedidos;
	}
	
	public double getValorTotal() {
		double total = 0;
		for(int i = 0; i < pedidos.size(); i++) {
			total+= pedidos.get(i).getValorTotal();
		}
		
		return total;
	}
}
