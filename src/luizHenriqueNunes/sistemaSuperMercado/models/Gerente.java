package luizHenriqueNunes.sistemaSuperMercado.models;

public class Gerente extends Funcionario {
	private final double SALARIO = 3200.5;

	public Gerente(String nome, String cpf) {
		super(nome, cpf);
	}

	public double darDesconto(double valor, double desconto) {
		if (valor < desconto) {
			throw new IllegalArgumentException("Valor do desconto superior ao do produto ");
		}
		return valor - desconto;

	}

	public void calcularSalario() {
		setSalario(SALARIO);
	}

}
