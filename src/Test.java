import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Cellulare telefono = new Cellulare();
		String scelta;

		do {
			System.out.println();
			System.out.println("1 Ricarica");
			System.out.println("2 Imposta tariffa");
			System.out.println("3 Chiama");
			System.out.println("4 Credito");
			System.out.println("5 Contatore chiamate");
			System.out.println("6 Azzera chiamate");
			System.out.println("7 Spegni");
			System.out.println("8 Rubrica");
			System.out.println("9 Slot machine");
			scelta = sc.nextLine();

			switch (scelta) {
			case "1":
				telefono.ricarica(sc);
				break;
			case "2":
				telefono.impostaTariffa(sc);
				break;
			case "3":
				telefono.chiama(sc);
				break;
			case "4":
				telefono.mostraCredito();
				break;
			case "5":
				telefono.mostraChiamate();
				break;
			case "6":
				telefono.azzeraChiamate();
				break;
			case "7":
				System.out.println("Spegnimento in corso...");
				break;
			case "8":
				telefono.rubrica(sc);
				break;
			case "9":
				telefono.slotMachine(sc);
				break;
			default:
				System.out.println("Scelta non valida.");
			}
		} while (!scelta.equals("7"));
	}
}