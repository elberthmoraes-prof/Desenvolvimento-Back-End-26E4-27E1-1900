package br.edu.infnet.app;

public class PedidoPadrao extends Pedido {
	
	public PedidoPadrao() {
		super();
	}

	public PedidoPadrao(String codigo, String cliente) {
		super(codigo, cliente);
	}

	public PedidoPadrao(String codigo, String cliente, int quantidade) {
		super(codigo, cliente, quantidade);
	}

	public PedidoPadrao(String codigo, String cliente, int quantidade, double valor) {
		super(codigo, cliente, quantidade, valor);
	}

	@Override
	public double calcularCustoTotal() {
		return this.getValor();
	}

	@Override
	public String obterStatusAtual() {
		return "Pedido padrão em processamento";
	}

	@Override
	public void emitir() {
		System.out.println("Emissão de um pedido padrão " + this.getCodigo());
	}
}