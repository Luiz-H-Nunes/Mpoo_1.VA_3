package luizHenriqueNunes.sistemaSuperMercado.models;

import java.util.List;

public class Compra {
	public int id;
	private double valor;
	private List<Produto> produtos;

	public Compra(int id, double valor, List<Produto> produtos) {

		this.id = id;
		this.valor = valor;
		this.produtos = produtos;
	}

	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Compra [id=" + id + ", valor=" + valor + ", produtos=" + produtos + ", getId()=" + getId()
				+ ", getValor()=" + getValor() + ", getProdutos()=" + getProdutos() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

}
