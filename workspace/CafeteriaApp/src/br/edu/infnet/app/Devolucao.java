package br.edu.infnet.app;

public class Devolucao implements Rastreavel {

	private String codigo;
	
	public Devolucao(String codigo) {
		this.codigo = codigo;
	}
	
	public void impressao() {
		System.out.println("O produto " + codigo + " foi devolvido com sucesso!!!");
	}

	@Override
	public String obterStatusAtual() {
		return "Devolução realizada";
	}

	@Override
	public void emitir() {
		System.out.println("Devolução " + codigo);
	}
}