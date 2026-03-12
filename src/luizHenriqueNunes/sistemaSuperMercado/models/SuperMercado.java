package luizHenriqueNunes.sistemaSuperMercado.models;

import java.util.List;

import javax.swing.JOptionPane;

public class SuperMercado {
	public String nome;
	private Funcionario gerente;
	private List<Compra> compras;

	public SuperMercado(String nome, Funcionario gerente, List<Compra> compras) {
		super();
		this.nome = nome;
		this.gerente = gerente;
		this.compras = compras;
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

	public List<Compra> getCompras() {
		return compras;
	}

	public void addCompras(Compra compras) {
		if (getCompras().stream().anyMatch(n -> n.getId() == compras.id)) {
			JOptionPane.showInternalMessageDialog(null, "Id já existente");
		} else {
			getCompras().add(compras);
		}
	}

}
