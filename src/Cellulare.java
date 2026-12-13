import java.util.ArrayList;
import java.util.Scanner;

public class Cellulare {

	// il credito e la tariffa sono in centesimi, cosi' i conti restano precisi
	private int creditoDisponibile;
	private int chiamateEffettuate;
	private int tariffa;

	// rubrica: il nome e il numero di un contatto hanno lo stesso indice
	private ArrayList<String> nomi = new ArrayList<String>();
	private ArrayList<String> numeri = new ArrayList<String>();
	// numeri chiamati, per il dettaglio delle chiamate
	private ArrayList<String> storico = new ArrayList<String>();

	public void ricarica(Scanner sc) {
		System.out.println("Scegli l'importo della ricarica: 5, 10 o 25 euro");
		int importo = sc.nextInt();
		sc.nextLine();

		if (importo == 5 || importo == 10 || importo == 25) {
			creditoDisponibile = creditoDisponibile + importo * 100;
			System.out.println("SMS: ricarica di " + importo + " euro effettuata.");
			mostraCredito();
		} else {
			System.out.println("SMS: importo non valido, ricarica annullata.");
		}
	}

	public void impostaTariffa(Scanner sc) {
		System.out.println("Inserisci la tariffa in centesimi al minuto:");
		int nuovaTariffa = sc.nextInt();
		sc.nextLine();

		if (nuovaTariffa > 0) {
			tariffa = nuovaTariffa;
			System.out.println("SMS: nuova tariffa attiva, " + tariffa + " centesimi al minuto.");
		} else {
			System.out.println("SMS: tariffa non valida.");
		}
	}

	public void chiama(Scanner sc) {
		if (tariffa == 0) {
			System.out.println("Impossibile chiamare: imposta prima una tariffa.");
		} else if (creditoDisponibile == 0) {
			System.out.println("Impossibile chiamare: credito esaurito.");
		} else {
			String numero = scegliNumero(sc);

			if (numero.equals("")) {
				System.out.println("Chiamata annullata.");
			} else {
				System.out.println("Quanti minuti vuoi parlare?");
				int minuti = sc.nextInt();
				sc.nextLine();

				if (minuti > 0) {
					int costo = minuti * tariffa;
					System.out.println("Chiamata a " + nomeONumero(numero) + " in corso...");

					if (costo > creditoDisponibile) {
						creditoDisponibile = 0;
						System.out.println("SMS: chiamata interrotta, credito esaurito.");
					} else {
						creditoDisponibile = creditoDisponibile - costo;
						System.out.println("Chiamata terminata. Costo: " + costo / 100.0 + " euro");
					}

					chiamateEffettuate++;
					storico.add(numero);
					mostraCredito();
				} else {
					System.out.println("Durata non valida.");
				}
			}
		}
	}

	public void mostraCredito() {
		System.out.println("Credito disponibile: " + creditoDisponibile / 100.0 + " euro");
	}

	// restituisce il numero da chiamare, oppure "" se la scelta non e' valida
	public String scegliNumero(Scanner sc) {
		System.out.println("1 Chiama dalla rubrica");
		System.out.println("2 Digita il numero");
		String scelta = sc.nextLine();

		if (scelta.equals("1")) {
			mostraRubrica();

			if (nomi.size() > 0) {
				System.out.println("Scegli l'indice del contatto:");
				int indice = sc.nextInt();
				sc.nextLine();

				if (indice >= 1 && indice <= nomi.size()) {
					return numeri.get(indice - 1);
				}
				System.out.println("Indice non valido.");
			}
		} else if (scelta.equals("2")) {
			System.out.println("Digita il numero da comporre:");
			return sc.nextLine();
		} else {
			System.out.println("Scelta non valida.");
		}
		return "";
	}

	public void mostraRubrica() {
		if (nomi.size() == 0) {
			System.out.println("La rubrica e' vuota.");
		} else {
			for (int i = 0; i < nomi.size(); i++) {
				System.out.println((i + 1) + ". " + nomi.get(i) + " - " + numeri.get(i));
			}
		}
	}

	public void aggiungiContatto(Scanner sc) {
		System.out.println("Nome del contatto:");
		String nome = sc.nextLine();
		System.out.println("Numero di telefono:");
		String numero = sc.nextLine();

		if (nome.equals("") || numero.equals("")) {
			System.out.println("Nome e numero sono obbligatori.");
		} else if (cercaNumero(numero) >= 0) {
			System.out.println("Numero gia' presente in rubrica.");
		} else {
			nomi.add(nome);
			numeri.add(numero);
			System.out.println("Contatto salvato.");
		}
	}

	public void rimuoviContatto(Scanner sc) {
		mostraRubrica();

		if (nomi.size() > 0) {
			System.out.println("Scegli l'indice del contatto da rimuovere:");
			int indice = sc.nextInt();
			sc.nextLine();

			if (indice >= 1 && indice <= nomi.size()) {
				nomi.remove(indice - 1);
				numeri.remove(indice - 1);
				System.out.println("Contatto rimosso.");
			} else {
				System.out.println("Indice non valido.");
			}
		}
	}

	public void rubrica(Scanner sc) {
		String scelta;

		do {
			System.out.println();
			System.out.println("1 Visualizza contatti");
			System.out.println("2 Aggiungi contatto");
			System.out.println("3 Rimuovi contatto");
			System.out.println("4 Esci");
			scelta = sc.nextLine();

			switch (scelta) {
			case "1":
				mostraRubrica();
				break;
			case "2":
				aggiungiContatto(sc);
				break;
			case "3":
				rimuoviContatto(sc);
				break;
			case "4":
				break;
			default:
				System.out.println("Scelta non valida.");
			}
		} while (!scelta.equals("4"));
	}

	// restituisce la posizione del numero in rubrica, oppure -1 se non c'e'
	public int cercaNumero(String numero) {
		int posizione = -1;

		for (int i = 0; i < numeri.size(); i++) {
			if (numeri.get(i).equals(numero)) {
				posizione = i;
			}
		}

		return posizione;
	}

	// se il numero e' in rubrica restituisce il nome, altrimenti il numero
	public String nomeONumero(String numero) {
		int posizione = cercaNumero(numero);

		if (posizione >= 0) {
			return nomi.get(posizione);
		}
		return numero;
	}

	public void mostraChiamate() {
		for (int i = 0; i < storico.size(); i++) {
			System.out.println((i + 1) + ". " + nomeONumero(storico.get(i)));
		}
		System.out.println("Chiamate effettuate: " + chiamateEffettuate);
	}

	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		storico = new ArrayList<String>();
		System.out.println("Contatore delle chiamate azzerato.");
	}

	public void slotMachine(Scanner sc) {
		int partite = 0;
		int vittorie = 0;
		String scelta;

		do {
			System.out.println();
			System.out.println("1 Gioca");
			System.out.println("2 Esci");
			scelta = sc.nextLine();

			if (scelta.equals("1")) {
				// numero intero a caso da 1 a 5
				int a = (int) (Math.random() * 5) + 1;
				int b = (int) (Math.random() * 5) + 1;
				int c = (int) (Math.random() * 5) + 1;
				System.out.println(a + " - " + b + " - " + c);
				partite++;

				if (a == b && b == c) {
					vittorie++;
					System.out.println("Hai vinto!");
				} else {
					System.out.println("Hai perso.");
				}
			} else if (!scelta.equals("2")) {
				System.out.println("Scelta non valida.");
			}
		} while (!scelta.equals("2"));

		System.out.println("Hai vinto " + vittorie + " volte su " + partite + " partite giocate.");
	}
}