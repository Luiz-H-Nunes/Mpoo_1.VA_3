package luizHenriqueNunes.sistemaSuperMercado.models;

import java.util.List;

public class SuperMercado {
	public String nome;
	private Funcionario gerente;
	private List<Produto> produtos;

	public SuperMercado(String nome, Funcionario gerente, List<Produto> produtos) {
		super();
		this.nome = nome;
		this.gerente = gerente;
		this.produtos = produtos;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Funcionario getGerente() {
		return gerente;
	}

	public void setGerente(Funcionario gerente) {
		this.gerente = gerente;
	}

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

}
