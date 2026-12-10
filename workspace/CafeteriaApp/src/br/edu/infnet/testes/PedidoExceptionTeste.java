package br.edu.infnet.testes;

import br.edu.infnet.app.Endereco;
import br.edu.infnet.app.HistoricoArquivo;
import br.edu.infnet.app.PedidoNaoProcessadoException;
import br.edu.infnet.app.PedidoPadrao;

public class PedidoExceptionTeste {

	public static void main(String[] args) {
		
//		String[] nomes = {"Elberth", "Lins", "Costa", "Moraes"};
//		
//		for(String nome: nomes) {
//			HistoricoArquivo.registrar(nome);
//		}
		
		try {
			Endereco endereco = new Endereco("Rua São Jose, 90", "Rio de Janeiro", "22.222-111");
			
			PedidoPadrao padrao = new PedidoPadrao();
			padrao.setCodigo("ABC-1234");
			padrao.setValor(100);
			padrao.setEndereco(endereco);
			padrao.processar();
			
			HistoricoArquivo.registrar("SUCESSO - " + padrao.getCodigo());
		} catch (PedidoNaoProcessadoException e) {
			System.out.println("[ERROR] " + e.getMessage());
		} finally {
			System.out.println("Fim!!!");
		}
	}
}