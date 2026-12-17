package br.edu.infnet.testes;

import java.util.ArrayList;
import java.util.List;

import br.edu.infnet.app.CriterioPedido;
import br.edu.infnet.app.Pedido;
import br.edu.infnet.app.PedidoExpresso;
import br.edu.infnet.app.PedidoPadrao;
import br.edu.infnet.app.Prioridade;

public class LambdaTeste {

	public static void main(String[] args) {
		
		Pedido p1 = new PedidoPadrao("PED001", "Elberth", 10, 25);
		p1.setPrioridade(Prioridade.URGENTE);

		Pedido p2 = new PedidoPadrao("PED002", "Stephanie", 20, 15);

		Pedido p3 = new PedidoExpresso("PED003", "José Guilherme", 5, 30, Prioridade.URGENTE, null);

		Pedido p4 = new PedidoPadrao("PED004", "Gabriel Barboza", 30, 5);
		p4.setPrioridade(Prioridade.LEVE);

		List<Pedido> lista = new ArrayList<Pedido>();
		lista.add(p1);
		lista.add(p2);
		lista.add(p3);
		lista.add(p4);
		
		List<Pedido> aMinhaLista = new ArrayList<Pedido>();
		
		CriterioPedido criterioUrgente = pedido -> pedido.getPrioridade() == Prioridade.URGENTE;
		aMinhaLista = filtrar(lista, criterioUrgente);
		for(Pedido p : aMinhaLista) {
			System.out.println("URGENTE? " + p.getCodigo());
		}
		aMinhaLista = novoFiltrar(lista, criterioUrgente);
		for(Pedido p : aMinhaLista) {
			System.out.println("NOVO URGENTE? " + p.getCodigo());
		}
		
		CriterioPedido criterioCaro = pedido -> pedido.getValor() > 10;
		aMinhaLista = filtrar(lista, criterioCaro);
		for(Pedido p : aMinhaLista) {
			System.out.println("CARO? " + p.getCodigo());
		}

		CriterioPedido criterioQtde = pedido -> pedido.getQuantidade() <= 10;
		
		aMinhaLista = filtrar(lista, criterioQtde);
		for(Pedido p : aMinhaLista) {
			System.out.println("POUCA QTDE? " + p.getCodigo());
		}
		
		List<Pedido> pedidosPadrao = filtrar(lista, meuPedido -> meuPedido.getPrioridade() == Prioridade.PADRAO);
		for(Pedido p : pedidosPadrao) {
			System.out.println("PADRÃO? " + p.getCodigo());
		}
	}
	
	private static List<Pedido> novoFiltrar(List<Pedido> pedidos, CriterioPedido criterio){

		return pedidos.stream().filter(criterio::testar).toList();
	}
	
	private static List<Pedido> filtrar(List<Pedido> pedidos, CriterioPedido criterio){

		List<Pedido> resultado = new ArrayList<Pedido>();
		
		for(Pedido p : pedidos) {
			if(criterio.testar(p)) {
				resultado.add(p);
			}
		}
		
		return resultado;
	}
}
