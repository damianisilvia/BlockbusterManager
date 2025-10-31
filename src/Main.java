import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Videoteca videoteca = new Videoteca();

        // Aggiungo clienti di esempio
        videoteca.aggiungiCliente(new Cliente("CF123", "Mario", "Rossi", "1234567890", LocalDate.now()));
        videoteca.aggiungiCliente(new Cliente("CF456", "Anna", "Bianchi", "0987654321", LocalDate.now()));
        videoteca.aggiungiCliente(new Cliente("ABC123", "Mario", "Rossi", "1234567890", LocalDate.of(2020, 1, 10)));
        videoteca.aggiungiCliente(new Cliente("DEF456", "Luigi", "Verdi", "2345678901", LocalDate.of(2021, 5, 22)));
        videoteca.aggiungiCliente(new Cliente("GHI789", "Anna", "Bianchi", "3456789012", LocalDate.of(2022, 8, 14)));
        videoteca.aggiungiCliente(new Cliente("JKL012", "Giulia", "Neri", "4567890123", LocalDate.of(2019, 12, 3)));
        videoteca.aggiungiCliente(new Cliente("MNO345", "Carlo", "Gialli", "5678901234", LocalDate.of(2020, 7, 6)));
        videoteca.aggiungiCliente(new Cliente("PQR678", "Elena", "Azzurri", "6789012345", LocalDate.of(2021, 2, 18)));
        videoteca.aggiungiCliente(new Cliente("STU901", "Francesco", "Marroni", "7890123456", LocalDate.of(2023, 4, 9)));
        videoteca.aggiungiCliente(new Cliente("VWX234", "Sara", "Rosa", "8901234567", LocalDate.of(2018, 6, 30)));
        videoteca.aggiungiCliente(new Cliente("YZA567", "Luca", "Viola", "9012345678", LocalDate.of(2017, 9, 11)));
        videoteca.aggiungiCliente(new Cliente("BCD890", "Martina", "Celesti", "0123456789", LocalDate.of(2019, 11, 20)));

        // Aggiungo film di esempio
        videoteca.aggiungiFilm(new Film("Inception", "Christopher Nolan", 2010));
        videoteca.aggiungiFilm(new Film("Titanic", "James Cameron", 1997));
        videoteca.aggiungiFilm(new Film("Il Padrino", "Francis Ford Coppola", 1972));
        videoteca.aggiungiFilm(new Film("Forrest Gump", "Robert Zemeckis", 1994));
        videoteca.aggiungiFilm(new Film("The Dark Knight", "Christopher Nolan", 2008));
        videoteca.aggiungiFilm(new Film("Pulp Fiction", "Quentin Tarantino", 1994));
        videoteca.aggiungiFilm(new Film("Fight Club", "David Fincher", 1999));
        videoteca.aggiungiFilm(new Film("Interstellar", "Christopher Nolan", 2014));
        videoteca.aggiungiFilm(new Film("Schindler's List", "Steven Spielberg", 1993));
        videoteca.aggiungiFilm(new Film("Gladiatore", "Ridley Scott", 2000));
        videoteca.aggiungiFilm(new Film("Matrix", "Wachowski Sisters", 1999));
        videoteca.aggiungiFilm(new Film("Shutter Island", "Martin Scorsese", 2010));
        videoteca.aggiungiFilm(new Film("La La Land", "Damien Chazelle", 2016));
        videoteca.aggiungiFilm(new Film("Joker", "Todd Phillips", 2019));
        videoteca.aggiungiFilm(new Film("Il Signore degli Anelli", "Peter Jackson", 2001));
        videoteca.aggiungiFilm(new Film("Star Wars", "George Lucas", 1977));
        videoteca.aggiungiFilm(new Film("Harry Potter", "Chris Columbus", 2001));
        videoteca.aggiungiFilm(new Film("Avatar", "James Cameron", 2009));
        videoteca.aggiungiFilm(new Film("C'era una volta in America", "Sergio Leone", 1984));
        videoteca.aggiungiFilm(new Film("The Wolf of Wall Street", "Martin Scorsese", 2013));

        int scelta = 0;

        do {
            System.out.println("\n--- MENU VIDEOTECA ---");
            System.out.println("1. Aggiungi cliente");
            System.out.println("2. Aggiungi film");
            System.out.println("3. Noleggia film");
            System.out.println("4. Restituisci film");
            System.out.println("5. Stampa elenco clienti");
            System.out.println("6. Stampa film disponibili");
            System.out.println("7. Esci");
            System.out.print("Scelta: ");

            // input menu sicuro
            String input = scanner.nextLine();
            try {
                scelta = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Inserisci un numero valido!");
                continue;
            }

            switch (scelta) {
                case 1 -> {
                    System.out.print("Inserisci codice fiscale: ");
                    String cf = scanner.nextLine();
                    System.out.print("Inserisci nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Inserisci cognome: ");
                    String cognome = scanner.nextLine();
                    System.out.print("Inserisci telefono: ");
                    String telefono = scanner.nextLine();

                    Cliente nuovoCliente = new Cliente(cf, nome, cognome, telefono, LocalDate.now());
                    videoteca.aggiungiCliente(nuovoCliente);
                    System.out.println("✅ Cliente aggiunto!");
                }

                case 2 -> {
                    System.out.print("Inserisci titolo del film: ");
                    String titolo = scanner.nextLine();
                    System.out.print("Inserisci regista: ");
                    String regista = scanner.nextLine();

                    System.out.print("Inserisci anno di pubblicazione: ");
                    int anno;
                    try {
                        anno = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Anno non valido!");
                        break;
                    }

                    Film nuovoFilm = new Film(titolo, regista, anno);
                    videoteca.aggiungiFilm(nuovoFilm);
                    System.out.println("✅ Film aggiunto!");
                }

                case 3 -> {
                    System.out.print("Inserisci codice fiscale cliente: ");
                    String cf = scanner.nextLine();
                    Cliente cliente = videoteca.cercaCliente(cf);

                    if (cliente == null) {
                        System.out.println("❌ Cliente non trovato!");
                        break;
                    }

                    System.out.print("Inserisci titolo del film: ");
                    String titolo = scanner.nextLine();
                    Film film = videoteca.cercaLibro(titolo);

                    if (film == null) {
                        System.out.println("❌ Film non trovato!");
                        break;
                    }

                    if (!film.isDisponibile()) {
                        System.out.println("❌ Film non disponibile!");
                        break;
                    }

                    System.out.println("Durata noleggio: 1) 7 giorni  2) 15 giorni  3) 30 giorni");
                    int durataScelta;
                    try {
                        durataScelta = Integer.parseInt(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Input non valido, impostato 7 giorni.");
                        durataScelta = 1;
                    }

                    DurataNoleggio durata = switch (durataScelta) {
                        case 1 -> DurataNoleggio.SETTE_GIORNI;
                        case 2 -> DurataNoleggio.QUINDICI_GIORNI;
                        case 3 -> DurataNoleggio.TRENTA_GIORNI;
                        default -> DurataNoleggio.SETTE_GIORNI;
                    };

                    videoteca.registraNoleggio(cliente, film, LocalDate.now(), durata);
                    System.out.println("✅ Noleggio registrato!");
                }

                case 4 -> {
                    System.out.print("Inserisci titolo del film da restituire: ");
                    String titolo = scanner.nextLine();
                    Film film = videoteca.cercaLibro(titolo);

                    if (film == null) {
                        System.out.println("❌ Film non trovato!");
                        break;
                    }

                    videoteca.restituisciFilm(film);
                    System.out.println("✅ Film restituito!");
                }

                case 5 -> videoteca.stampaElencoClienti();

                case 6 -> videoteca.stampaElencoFilmDisponibili();

                case 7 -> System.out.println("👋 Arrivederci!");

                default -> System.out.println("⚠️ Scelta non valida!");
            }

        } while (scelta != 7);

        scanner.close();
    }
}
