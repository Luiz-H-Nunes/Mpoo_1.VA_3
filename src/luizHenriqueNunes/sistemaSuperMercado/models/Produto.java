package luizHenriqueNunes.sistemaSuperMercado.models;

import java.time.LocalDate;

public class Produto {
	public String codBarras;
	private String nome;
	protected double preco;
	private LocalDate validadeDate;
	private boolean IsPerecivel;

	public Produto(String codBarras, String nome, double preco, LocalDate validadeDate, boolean isPerecivel) {
		super();
		this.codBarras = codBarras;
		this.nome = nome;
		this.preco = preco;
		this.validadeDate = validadeDate;
		IsPerecivel = isPerecivel;
	}

	public String getCodBarras() {
		return codBarras;
	}

	public void setCodBarras(String codBarras) {
		this.codBarras = codBarras;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public LocalDate getValidadeDate() {
		return validadeDate;
	}

	public void setValidadeDate(LocalDate validadeDate) {
		this.validadeDate = validadeDate;
	}

	public boolean isIsPerecivel() {
		return IsPerecivel;
	}

	public void setIsPerecivel(boolean isPerecivel) {
		IsPerecivel = isPerecivel;
	}

}
