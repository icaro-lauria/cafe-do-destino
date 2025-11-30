package View;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import BebidasModel.ExpressoModel;
import BebidasModel.LatteModel;
import BebidasModel.MochaModel;
import Controller.CafeController;
import Controller.ComandaController;
import Model.FuncionarioModel;
import Model.PedidoModel;
import Model.ProdutoModel;

public class Main {

	public static CafeController cafe = new CafeController();
	
	public static List<ProdutoModel> cardapio = new ArrayList<ProdutoModel>();
	public static List<PedidoModel> estoque = new ArrayList<PedidoModel>();
	public static List<PedidoModel> vendas = new ArrayList<PedidoModel>();
	
	public static Random rand = new Random();
	public static Scanner sc = new Scanner(System.in);
	
	public int valor;
	
	public static void main(String[] args) {
		///Controllers
		///Listas
		List<ComandaController> comandas = new ArrayList<ComandaController>();
		///Criando Cardapio
		cardapio.add(new LatteModel("Latte",15.90));
		cardapio.add(new ExpressoModel("Expresso",10.90));
		cardapio.add(new MochaModel("Mocha",18.90));
		///Preparar Estoque e Vendas
		for(int i = 0; i < cardapio.size(); i++) {
			estoque.add(new PedidoModel(cardapio.get(i), 0));
			vendas.add(new PedidoModel(cardapio.get(i), 0));
		}
		
		///Introdução///
		System.out.println("Seja bem vindo ao Café do Destino!");
		System.out.println("Qual o seu nome?");
		String nomeFuncionario = sc.nextLine();
		if(nomeFuncionario.equals("Pedro")) {
			System.out.println("... Oh. Chegou atrasado novamente.");
		}else {
			System.out.println("É um prazer te ter trabalhando conosco "+nomeFuncionario+"!");
		}
		FuncionarioModel funcionario = new FuncionarioModel(nomeFuncionario, "000", 10*(5+rand.nextInt(0, 6)));
		System.out.println("Você estará encarregado da supervisão da loja durante este dia.");
		System.out.println("Trate bem os clientes e não esqueça de preparar as bebidas!");
		System.out.println("Você deve vender pelo menos R$"+funcionario.getSalario()
		+" para pagar o seu salário sem fechar o caixa em vermelho!");
		System.out.println();
		System.out.println();
		///-----///
		
		int op = 1;
		while(op != 0) {
			System.out.println("Escolha uma opção:");
			System.out.println("0 - Encerrar dia");
			System.out.println("1 - Mostrar Cardápio");
			System.out.println("2 - Registrar cliente");
			System.out.println("3 - Gerenciar Comanda");
			System.out.println("4 - Exibir Estoque");
			System.out.println("5 - Preparar Produto");
			
			op = sc.nextInt(); // op = opção
	        sc.nextLine();

			switch(op) {
			case 0:
				System.out.println("Dia encerrado!");
				System.out.println("Foram feitos R$"+cafe.getCaixa());
				if(funcionario.getSalario() > cafe.getCaixa()) {
					cafe.setCaixa(cafe.getCaixa()-funcionario.getSalario());
					System.out.println("Devido as baixas vendas, o caixa terminou em vermelho por R$"
							+cafe.getCaixa()+"!");
					System.out.println("Melhores vendas da próxima vez "+funcionario.getNome()+"...");
				}else {
					cafe.setCaixa(cafe.getCaixa()-funcionario.getSalario());
					System.out.println("Você recebeu R$"+funcionario.getSalario()
					+" de salário! Restaram R$"+cafe.getCaixa()+" no caixa!");
					System.out.println("Bom trabalho "+funcionario.getNome()+"!");
				}
				cafe.emitirRelatorio(vendas);
				break;
			case 1:
				exibirCardapio(cardapio);
				break;
			case 2: //Registra clientes
		        System.out.println("Digite o nome do cliente: ");
		        String nome = sc.nextLine();
		        System.out.println("Digite o CPF do cliente (apenas números): ");
		        String cpf = sc.nextLine();
				comandas.add(cafe.registrarCliente(nome, cpf));
				break;
			case 3: // Gerenciar comandas
				gerenciarComandas(comandas);
				break;
			case 4: // Verificar Estoque
				exibirEstoque(estoque);
				break;
			case 5: // Preparar produto
				if(estoque.size() == 0) {
					System.out.println("Não existem produtos catalogados para serem preparados!");
				}else {
					int op2 = 1; // Opção 2 - Cozinha

					System.out.println("Qual o produto que você deseja preparar? "
							+ "(Insira um número entre: 0-"+(estoque.size()-1)+" para continuar)");
					exibirEstoque(estoque);
					
					op2 = sc.nextInt();
					while(op2 >= 0 && op2 < estoque.size()) {
						System.out.println("Aperte ENTER para continuar!");
						sc.nextLine();
						sc.nextLine();
						estoque.get(op2).getProduto().preparar();
						estoque.get(op2).setQtd(estoque.get(op2).getQtd()+5);
						System.out.println("5 "+estoque.get(op2).getProduto().getNome()+" preparados!");

						System.out.println("Você deseja continuar? "
								+ "(Insira um número entre: 0-"+(estoque.size()-1)+" para SIM)");
						exibirEstoque(estoque);
						
						op2 = sc.nextInt();
					}					
				}
				
				break;
			default:
				System.out.print("Opção inválida!");
				break;
			}
			System.out.println();	
		}
		sc.close();
	}

	public static void exibirCardapio(List<ProdutoModel> cardapio) {
		System.out.println("===Cardápio===");
		for(int i = 0; i < cardapio.size(); i++) {
			ProdutoModel atual = cardapio.get(i);
			System.out.println("("+i+")"+atual.getNome()+" R$"+atual.getValor());
		}
	}
	public static void exibirComandas(List<ComandaController> comandas) {
		if(comandas.size() > 0) {
			System.out.println("===Comandas===");
			for(int i = 0; i < comandas.size(); i++) {
				System.out.println("---Comanda "+i+"---");
				comandas.get(i).exibirComanda();
			}			
		}
		System.out.print("");
	}
	
	public static void exibirEstoque(List<PedidoModel> estoque) {
		if(estoque.size() > 0) {
			System.out.println("===Produtos===");
			for(int i = 0; i < estoque.size(); i++) {
				PedidoModel atual = estoque.get(i);
				System.out.println("("+i+") "+atual.getProduto().getNome()+" x"+atual.getQtd());
			}	
		}else {
			System.out.println("Não há produtos catalogados no estoque.");
		}
	}
	
	public static void gerenciarComandas(List<ComandaController> comandas) {
		if(comandas.size() == 0) {
			System.out.println("Nenhuma comanda aberta!");
		}else {
			System.out.println("Escolha o número da comanda ou Digite (-1) para sair!");
			exibirComandas(comandas);

			int op = sc.nextInt();
			while(op != -1 && comandas.size() != 0) {
				if(op < 0 || op >= comandas.size()) {
					System.out.println("Comanda inválida!");
				}else {
					ComandaController atual = comandas.get(op);
					boolean continuar = true;
					System.out.println("Qual o objetivo?");
					System.out.println(" 0 - Voltar");
					System.out.println(" 1 - Adicionar Pedido");
					System.out.println(" 2 - Pagar Comanda");
					op = sc.nextInt();
					while(continuar) {
						continuar = false;
						switch(op) {
						case 0: // Volta para as comandas
							break;
						case 1:
							while(op == 1 && op < cardapio.size()) { // Processar Pedido
								exibirCardapio(cardapio);
								System.out.println("Digite o número do pedido"); int pedido = sc.nextInt();
								
								if(pedido >= 0 && pedido < cardapio.size()) {
									System.out.println("Digite a quantidade");		 int qtd = sc.nextInt();
									if(qtd > 0)
										cafe.processarPedido(new PedidoModel(cardapio.get(pedido),qtd), atual, estoque);
									else
										System.out.println("Não é possível comprar 0 de um pedido!");									
								}else {
									System.out.println("Pedido inválido!");
								}
								System.out.println("Mais algum pedido? (1 - Sim | Qualquer - Não)");
								op = sc.nextInt();
							}							
							break;
						case 2: // Pagar a comanda
							if(cafe.fecharComanda(atual)) {
								for(int i = 0; i < atual.getComanda().getPedidos().size(); i++) {
									PedidoModel pedidoAtual = atual.getComanda().getPedidos().get(i);
									for(int j = 0; j < vendas.size(); j++) {
										PedidoModel produtoAtual = vendas.get(j);
										if(pedidoAtual.getProduto().getNome() == vendas.get(j).getProduto().getNome()){
											produtoAtual.setQtd(produtoAtual.getQtd()+pedidoAtual.getQtd());
											System.out.println(produtoAtual.getProduto().getNome()+":"+produtoAtual.getQtd());
										}
									}
								}
								comandas.remove(atual);
								System.out.println("Caixa: "+cafe.getCaixa());
							}else {
								System.out.println(atual.getCliente()+" não teve dinheiro suficiente para pagar!");
							}
							break;
						default:
							System.out.println("Opção inválida!");
							continuar = true;
							break;
						}

						if(continuar) op = sc.nextInt();						
					}
					return;
				}
				System.out.println("Escolha o número da comanda ou Digite (-1) para sair!");
				exibirComandas(comandas);
				op = sc.nextInt();
			}
		}
	}
	
}

