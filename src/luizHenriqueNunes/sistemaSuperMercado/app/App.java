package luizHenriqueNunes.sistemaSuperMercado.app;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import luizHenriqueNunes.sistemaSuperMercado.models.Compra;
import luizHenriqueNunes.sistemaSuperMercado.models.Gerente;
import luizHenriqueNunes.sistemaSuperMercado.models.Produto;
import luizHenriqueNunes.sistemaSuperMercado.models.SuperMercado;
import luizHenriqueNunes.sistemaSuperMercado.repository.BancoDeDados;

public class App {
	private SuperMercado superMercado;

	public static void main(String[] args) {
		BancoDeDados bancoDeDados = new BancoDeDados();
		bancoDeDados.createBase();
		bancoDeDados.inicializarBase();
		bancoDeDados.addProduto(new Produto("PROODO2", "biscoito", 1.5, LocalDate.of(2023, 02, 01), false));

		Gerente gerente = new Gerente("Jose Santos", "111.111.111-11");

		App app = new App();
		app.setSuperMercado(new SuperMercado("MPOO SuperMerkat", gerente, new ArrayList<Compra>()));
		SuperMercado superMercado = app.getSuperMercado();
		superMercado.addCompras(new Compra(1, 9.00, new ArrayList<Produto>(
				List.of(new Produto("PROODO1", "feijão da Serra", 9.0, LocalDate.of(2022, 10, 12), false)))));
		superMercado
				.addCompras(new Compra(2, 14,
						new ArrayList<Produto>(List.of(
								new Produto("PROODO1", "feijão da Serra", 9.0, LocalDate.of(2022, 10, 12), false),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true),
								new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true)))));

		ArrayList<Produto> biscoito = new ArrayList<Produto>();
		for (int i = 0; i < 100; i++) {
			biscoito.add(new Produto("PROODO2", "biscoito", 1.5, LocalDate.of(2023, 02, 01), false));
		}
		superMercado.addCompras(new Compra(3, gerente.darDesconto(150, 15), biscoito));

		superMercado.addCompras(new Compra(4, 22.5,
				IntStream.range(0, 100)
						.mapToObj(i -> new Produto("PROODO3", "Laranja", 0.5, LocalDate.of(2022, 8, 30), true))
						.collect(Collectors.toCollection(ArrayList::new))));

		System.out.println(gerente.getNome() + gerente.getCpf() + gerente.getSalario());

		superMercado.getCompras().stream().forEach(n -> System.out.println(n));

	}

	public SuperMercado getSuperMercado() {
		return superMercado;
	}

	public void setSuperMercado(SuperMercado superMercado) {
		this.superMercado = superMercado;
	}

}
