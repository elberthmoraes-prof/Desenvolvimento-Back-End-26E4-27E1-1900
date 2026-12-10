package br.edu.infnet.app;

public class PedidoExpresso extends Pedido {
	
	private double taxaUrgencia;

	public PedidoExpresso(String codigo, String cliente, int quantidade, double valor, Prioridade prioridade, Endereco endereco) {
		super(codigo, cliente, quantidade, valor);
		this.setPrioridade(prioridade);
		this.setEndereco(endereco);
	}

	public PedidoExpresso(String codigo, String cliente, int quantidade, double valor, Prioridade prioridade, Endereco endereco, double taxaUrgencia) {
		this(codigo, cliente, quantidade, valor, prioridade, endereco);
		this.taxaUrgencia = taxaUrgencia;
	}
	
	public double getTaxaUrgencia() {
		return taxaUrgencia;
	}
	
	public void setTaxaUrgencia(double taxaUrgencia) {
		this.taxaUrgencia = taxaUrgencia;
	}

	@Override
	public double calcularCustoTotal() {
		return getValor() + taxaUrgencia;
	}


	@Override
	public String obterStatusAtual() {
		return "Pedido expresso em processamento";
	}

	@Override
	public void emitir() {
		System.out.println("Pedido expresso rastreado através do código " + this.getCodigo());
	}	
}