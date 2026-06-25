package concessionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Automobile> automobili = new ArrayList<>();

        automobili.add(new Automobile(1, "Fiat", "Panda", "Utilitarie",
                2024, 16500.00, "panda.jpg"));
        automobili.add(new Automobile(2, "Jeep", "Renegade", "SUV",
                2023, 29500.00, "renegade.jpg"));
        automobili.add(new Automobile(3, "Mazda", "MX-5", "Sportive",
                2024, 36000.00, "mx5.jpg"));
        automobili.add(new Automobile(4, "Fiat", "500e", "Elettriche",
                2025, 29950.00, "500e.jpg"));

        Scanner scanner = new Scanner(System.in);
        int scelta;

        do {
            System.out.println("\n--- CONCESSIONARIO ---");
            System.out.println("1. Visualizza tutte");
            System.out.println("2. Calcola prezzo medio");
            System.out.println("3. Automobile meno cara");
            System.out.println("4. Automobile più cara");
            System.out.println("5. Automobile più recente");
            System.out.println("6. Cerca per categoria");
            System.out.println("0. Esci");
            System.out.print("Scelta: ");

            scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {
                case 1:
                    visualizzaTutte(automobili);
                    break;
                case 2:
                    System.out.printf("Prezzo medio: euro %.2f%n",
                            calcolaPrezzoMedio(automobili));
                    break;
                case 3:
                    System.out.println("Meno cara: " + trovaMenoCara(automobili));
                    break;
                case 4:
                    System.out.println("Più cara: " + trovaPiuCara(automobili));
                    break;
                case 5:
                    System.out.println("Più recente: " + trovaPiuRecente(automobili));
                    break;
                case 6:
                    System.out.print("Categoria: ");
                    String categoria = scanner.nextLine();
                    visualizzaPerCategoria(automobili, categoria);
                    break;
                case 0:
                    System.out.println("Programma terminato.");
                    break;
                default:
                    System.out.println("Scelta non valida.");
            }

        } while (scelta != 0);

        scanner.close();
    }

    public static void visualizzaTutte(List<Automobile> automobili) {
        for (Automobile automobile : automobili) {
            System.out.println(automobile);
        }
    }

    public static double calcolaPrezzoMedio(List<Automobile> automobili) {
        double somma = 0;

        for (Automobile automobile : automobili) {
            somma += automobile.getPrezzo();
        }

        return somma / automobili.size();
    }

    public static Automobile trovaMenoCara(List<Automobile> automobili) {
        Automobile menoCara = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getPrezzo() < menoCara.getPrezzo()) {
                menoCara = automobile;
            }
        }

        return menoCara;
    }

    public static Automobile trovaPiuCara(List<Automobile> automobili) {
        Automobile piuCara = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getPrezzo() > piuCara.getPrezzo()) {
                piuCara = automobile;
            }
        }

        return piuCara;
    }

    public static Automobile trovaPiuRecente(List<Automobile> automobili) {
        Automobile piuRecente = automobili.get(0);

        for (Automobile automobile : automobili) {
            if (automobile.getAnno() > piuRecente.getAnno()) {
                piuRecente = automobile;
            }
        }

        return piuRecente;
    }

    public static void visualizzaPerCategoria(List<Automobile> automobili,
                                               String categoria) {
        boolean trovata = false;

        for (Automobile automobile : automobili) {
            if (automobile.getCategoria().equalsIgnoreCase(categoria)) {
                System.out.println(automobile);
                trovata = true;
            }
        }

        if (!trovata) {
            System.out.println("Nessuna automobile trovata.");
        }
    }
}
