package luizHenriqueNunes.sistemaSuperMercado.uteis;

import java.time.LocalDate;

public class Verificador {
	private boolean verificarVencimento(LocalDate validadeProdurto) {

		return validadeProdurto.isBefore(LocalDate.now());

	}

}
