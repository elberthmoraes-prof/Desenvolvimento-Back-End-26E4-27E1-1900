package br.edu.infnet.testes;

import br.edu.infnet.app.Devolucao;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;
import br.edu.infnet.app.Rastreavel;

public class PedidoExpressoTeste {

	public static void main(String[] args) {
		
		Pedido[] pedidos = new Pedido[2];
				
		Rastreavel[] rastreaveis = new Rastreavel[3];
		
		PedidoPadrao padrao = new PedidoPadrao("ZAZ9999", "Zezinho", 5, 6);
		pedidos[0] = padrao;
		rastreaveis[0] = padrao;
		
		PedidoExpresso expresso = new PedidoExpresso("ABC1234", "Elberth", 10, 12, Prioridade.URGENTE, null);
		expresso.setTaxaUrgencia(10);
		pedidos[1] = expresso;
		rastreaveis[1] = expresso;
		
		Devolucao devolucao = new Devolucao("ZAZ9999");
		devolucao.impressao();
		rastreaveis[2] = devolucao;
		
		double somaCustoTotal = 0;
		
		for(Pedido pedido : pedidos) {
			
			double custoTotal = pedido.calcularCustoTotal();
			
			somaCustoTotal = somaCustoTotal + custoTotal;
			
			System.out.println("Pedido - código: " + pedido.getCodigo());
			System.out.println("Pedido - custo total: " + custoTotal);
			pedido.impressao();
			System.out.println();
		}
		
		System.out.println("Custo total de todos os pedidos = " + somaCustoTotal);
		
		System.out.println();
		
		System.out.println("Rastreáveis:");
		for(Rastreavel r : rastreaveis) {
			r.emitir();
			System.out.println("Status: " + r.obterStatusAtual());
		}
	}
}