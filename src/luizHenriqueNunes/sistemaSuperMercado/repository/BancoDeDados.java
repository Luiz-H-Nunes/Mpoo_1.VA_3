package luizHenriqueNunes.sistemaSuperMercado.repository;

import java.util.ArrayList;
import java.util.List;

import luizHenriqueNunes.sistemaSuperMercado.models.Produto;

public class BancoDeDados {
	private List<Produto> produtos;

	public BancoDeDados(List<Produto> produtos) {
		this.produtos = produtos;
	}

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

	public void createBase() {
		setProdutos(new ArrayList<Produto>());
	}

	public void inicializarBase() {

	}

	private Produto buscarProduto(Produto produto) {
		if (getProdutos().contains(produto)) {
			return produto;
		}

		throw new IllegalArgumentException("Produto não Encontardo");

	}

	public boolean IsProduto(Produto produto) {
		return produto.getClass().equals(Produto.class);
	}

}
