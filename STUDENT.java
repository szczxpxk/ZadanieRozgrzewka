import java.util.*;

class STUDENT {
    String imie;
    String nazwisko;
    double ocena;
    char plec;
    String kierunek;

    static ArrayList<STUDENT> listaStudentow = new ArrayList<>();

    STUDENT(String imie, String nazwisko, double ocena, char plec, String kierunek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.ocena = ocena;
        this.plec = plec;
        this.kierunek = kierunek;

        listaStudentow.add(this);

        WyswietlInformacje();
        ZmienKierunek(this.kierunek);
        ZmienOcene(this.ocena);
    }

    void WyswietlInformacje() {
        System.out.println("Imię: " + imie + " | Nazwisko: " + nazwisko +
                " | Ocena: " + ocena + " | Płeć: " + plec +
                " | Kierunek: " + kierunek);
    }

    void ZmienKierunek(String nowyKierunek) {
        this.kierunek = nowyKierunek;
        System.out.println("Zmieniono kierunek na: " + nowyKierunek);
        WyswietlInformacje();
    }

    void ZmienOcene(double nowaOcena) {
        this.ocena = nowaOcena;
        System.out.println("Zmieniono ocenę na: " + nowaOcena);
        WyswietlInformacje();
    }

    double ObliczSredniaOcen() {
        if (listaStudentow.isEmpty()) return 0;
        double suma = 0;
        for (STUDENT s : listaStudentow)
            suma += s.ocena;
        return suma / listaStudentow.size();
    }

    void ZmienImie(String noweImie) {
        this.imie = noweImie;
        System.out.println("Zmieniono imię na: " + noweImie);
    }

    void ZmienNazwisko(String noweNazwisko) {
        this.nazwisko = noweNazwisko;
        System.out.println("Zmieniono nazwisko na: " + noweNazwisko);
    }

    boolean SprawdzZaliczenie() {
        return this.ocena >= 3.0;
    }

    void UstawPlec(char nowaPlec) {
        this.plec = nowaPlec;
        System.out.println("Zmieniono płeć na: " + nowaPlec);
    }

    static void WyswietlSredniaOcenaKierunku(String kierunek) {
        double suma = 0;
        int licznik = 0;
        for (STUDENT s : listaStudentow) {
            if (s.kierunek.equalsIgnoreCase(kierunek)) {
                suma += s.ocena;
                licznik++;
            }
        }
        if (licznik > 0) {
            System.out.println("Średnia ocen dla kierunku " + kierunek + " = " + (suma / licznik));
        } else {
            System.out.println("Brak studentów na kierunku " + kierunek);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ilu studentów chcesz dodać? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            System.out.print("Imię: ");
            String imie = sc.nextLine();
            System.out.print("Nazwisko: ");
            String nazwisko = sc.nextLine();
            System.out.print("Ocena: ");
            double ocena = sc.nextDouble();
            System.out.print("Płeć (M/K): ");
            char plec = sc.next().charAt(0);
            sc.nextLine();
            System.out.print("Kierunek: ");
            String kierunek = sc.nextLine();

            new STUDENT(imie, nazwisko, ocena, plec, kierunek);
        }

        boolean kontynuuj = true;
        while (kontynuuj) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Wyświetl wszystkich studentów");
            System.out.println("2. Zmień dane studenta");
            System.out.println("3. Sprawdź zaliczenie");
            System.out.println("4. Średnia ocen wszystkich studentów");
            System.out.println("5. Średnia ocen danego kierunku");
            System.out.println("6. Zakończ");
            System.out.print("Wybierz opcję: ");
            int wybor = sc.nextInt();
            sc.nextLine();

            switch (wybor) {
                case 1:
                    for (STUDENT s : listaStudentow)
                        s.WyswietlInformacje();
                    break;

                case 2:
                    System.out.print("Podaj imię studenta: ");
                    String szukane = sc.nextLine();
                    STUDENT znaleziony = null;
                    for (STUDENT s : listaStudentow)
                        if (s.imie.equalsIgnoreCase(szukane)) znaleziony = s;

                    if (znaleziony == null) {
                        System.out.println("Nie znaleziono studenta.");
                        break;
                    }

                    System.out.println("Co chcesz zmienić?");
                    System.out.println("1. Imię");
                    System.out.println("2. Nazwisko");
                    System.out.println("3. Kierunek");
                    System.out.println("4. Ocenę");
                    System.out.println("5. Płeć");
                    int opcja = sc.nextInt();
                    sc.nextLine();

                    switch (opcja) {
                        case 1:
                            System.out.print("Nowe imię: ");
                            znaleziony.ZmienImie(sc.nextLine());
                            break;
                        case 2:
                            System.out.print("Nowe nazwisko: ");
                            znaleziony.ZmienNazwisko(sc.nextLine());
                            break;
                        case 3:
                            System.out.print("Nowy kierunek: ");
                            znaleziony.ZmienKierunek(sc.nextLine());
                            break;
                        case 4:
                            System.out.print("Nowa ocena: ");
                            znaleziony.ZmienOcene(sc.nextDouble());
                            sc.nextLine();
                            break;
                        case 5:
                            System.out.print("Nowa płeć (M/K): ");
                            znaleziony.UstawPlec(sc.next().charAt(0));
                            sc.nextLine();
                            break;
                        default:
                            System.out.println("Niepoprawny wybór!");
                    }
                    break;

                case 3:
                    System.out.print("Podaj imię studenta: ");
                    String im = sc.nextLine();
                    for (STUDENT s : listaStudentow)
                        if (s.imie.equalsIgnoreCase(im))
                            System.out.println("Czy zaliczył? " + s.SprawdzZaliczenie());
                    break;

                case 4:
                    if (!listaStudentow.isEmpty())
                        System.out.println("Średnia ocen wszystkich studentów = " + listaStudentow.get(0).ObliczSredniaOcen());
                    else
                        System.out.println("Brak studentów!");
                    break;

                case 5:
                    System.out.print("Podaj kierunek: ");
                    WyswietlSredniaOcenaKierunku(sc.nextLine());
                    break;

                case 6:
                    kontynuuj = false;
                    System.out.println("Koniec programu.");
                    break;

                default:
                    System.out.println("Niepoprawny wybór!");
            }
        }

        sc.close();
    }
}
