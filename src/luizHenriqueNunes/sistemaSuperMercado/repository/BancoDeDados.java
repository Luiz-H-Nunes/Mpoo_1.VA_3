package luizHenriqueNunes.sistemaSuperMercado.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JOptionPane;

import luizHenriqueNunes.sistemaSuperMercado.models.Produto;
import luizHenriqueNunes.sistemaSuperMercado.uteis.Verificador;

public class BancoDeDados {
	private List<Produto> produtos;

	public List<Produto> getProdutos() {
		return produtos;
	}

	public void setProdutos(List<Produto> produtos) {
		this.produtos = produtos;
	}

	public void createBase() {

		produtos = new ArrayList<Produto>();
	}

	public void inicializarBase() {
		addProduto(new Produto("PROODO1", "feijão da Serra", 9.0, LocalDate.of(2022, 10, 12), false));
		addProduto(new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true));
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

	public boolean addProduto(Produto produto) {
		if (getProdutos().contains(produto)) {
			JOptionPane.showMessageDialog(null, "Produto ja existente no sistema");
			return false;
		}
		if (new Verificador().verificarVencimento(produto.getValidadeDate())) {
			JOptionPane.showMessageDialog(null, "Produto Vencido");
			return false;
		}
		return getProdutos().add(produto);
	}

	public boolean remProduto(Produto produto) {
		return getProdutos().remove(produto);

	}

	public ArrayList<String> exibirProduto() {
		return getProdutos().stream().map(n -> n.getNome()).collect(Collectors.toCollection(ArrayList::new));
	}

}
