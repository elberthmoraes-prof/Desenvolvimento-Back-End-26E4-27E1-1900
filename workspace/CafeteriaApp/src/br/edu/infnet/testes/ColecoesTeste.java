package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class ColecoesTeste {

	public static void main(String[] args) {

		Map<Prioridade, Integer> quantidadePorPrioridade = new HashMap<Prioridade, Integer>();
		
		// URGENTE - 2
		// LEVE - 1

		// ========================================
		// CRIAÇÃO DOS OBJETOS
		// ========================================

		Pedido p1 = new PedidoPadrao("PED001", "Elberth", 10, 25);
		p1.setPrioridade(Prioridade.URGENTE);

		Pedido p2 = new PedidoPadrao("PED002", "Stephanie", 20, 15);
		//p2.setPrioridade(Prioridade.LEVE);

		Pedido p3 = new PedidoExpresso("PED003", "José Guilherme", 5, 30, Prioridade.URGENTE, null);

		Pedido p4 = new PedidoPadrao("PED004", "Gabriel Barboza", 30, 5);
		p4.setPrioridade(Prioridade.LEVE);

		// ========================================
		// ARRAY - TAMANHO FIXO
		// ========================================

		System.out.println("=== ARRAY ===");

		Pedido[] pedidos = new Pedido[5];
		pedidos[0] = p1;
		pedidos[1] = p2;
		pedidos[2] = p3;
		pedidos[3] = p4;

		System.out.println("QUANTIDADE DE POSIÇÕES: " + pedidos.length);

		for(Pedido pedido : pedidos) {

			System.out.println("Pedido: " + pedido);
		}

		System.out.println();

		System.out.println("PRIMEIRO OBJETO - ARRAY: " + pedidos[0]);

		// ========================================
		// ARRAYLIST - TAMANHO DINÂMICO
		// ========================================

		System.out.println();
		System.out.println("=== ARRAYLIST ===");

		List<Pedido> listaPedidos = new ArrayList<>();
		listaPedidos.add(p1);
		listaPedidos.add(p2);
		listaPedidos.add(p3);
		listaPedidos.add(p4);

		System.out.println("QUANTIDADE NA LISTA: " + listaPedidos.size());

		for(Pedido pedido : listaPedidos) {

			System.out.println("Pedido: " + pedido);
		}

		System.out.println();

		System.out.println("PRIMEIRO OBJETO - ARRAYLIST: " + listaPedidos.get(0));

		// =======================================
		// REFERÊNCIA DE OBJETOS
		// ========================================

		System.out.println();
		System.out.println("=== REFERÊNCIA DE OBJETOS ===");

		p1.setCodigo("PED999");

		System.out.println("Variável p1: " + p1.getCodigo());
		System.out.println("Array: " + pedidos[0].getCodigo());
		System.out.println("ArrayList: " + listaPedidos.get(0).getCodigo());
		// Os três pontos estão referenciando o mesmo objeto.

		// ========================================
		// REMOVE
		// ========================================

		System.out.println();
		System.out.println("=== REMOVENDO DA LISTA ===");

		//listaPedidos.remove(p2);

		System.out.println("QUANTIDADE NA LISTA: " + listaPedidos.size());

		for(Pedido pedido : listaPedidos) {

			Prioridade prioridade = pedido.getPrioridade();
			
			int quantidade = quantidadePorPrioridade.getOrDefault(prioridade, 0);
			
			System.out.println("Pedido: " + pedido);
			
			quantidadePorPrioridade.put(prioridade, quantidade + 1);
		}
		
		for(Map.Entry<Prioridade, Integer> item : quantidadePorPrioridade.entrySet()) {
			System.out.println("PRIORIDADE: " + item.getKey() + " - " + item.getValue());
		}

		/*
		 * Remover da lista não destrói o objeto.
		 * p2 continua existindo e continua no array.
		 */

		System.out.println();

		System.out.println("p2 continua existindo: " + p2);

		System.out.println("p2 continua no array: " + pedidos[1]);
		
		Prioridade aPrioridade = Prioridade.URGENTE;
		
		int qtdePedidosUrgentes = contarPorPedido(listaPedidos, aPrioridade);
		
		System.out.println("Quantos pedidos do tipo URGENTE foram realizados? " + qtdePedidosUrgentes);
	}
	
	private static int contarPorPedido(List<Pedido> pedidos, Prioridade prioridade){
		
		int qtde = 0;		

		for(Pedido p : pedidos) {

			if(p.getPrioridade() == prioridade) {
				qtde++;
			}
		}
		
		return qtde;
	}
}