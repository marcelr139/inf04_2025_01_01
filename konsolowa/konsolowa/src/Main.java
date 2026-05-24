import java.util.Random;

class operacje {
    private int[] tablica;
    private int rozmiar;

    public operacje(int rozmiar) {
        this.rozmiar = rozmiar;
        this.tablica = new int[rozmiar];

        Random los = new Random();
        for (int i = 0; i < rozmiar; i++) {
            this.tablica[i] = los.nextInt(1000) + 1;
        }
    }
    /**
     * **************************************************
     * nazwa metody: wyswietlTablice
     * opis metody: wyświetla wszystkie elementy tablicy w formacie indeks: wartość
     * parametry: brak
     * zwracany typ i opis: void - metoda nie zwraca wartości
     * **************************************************
     */
    public void wyswietlTablice() {
        for (int i = 0; i < rozmiar; i++) {
            System.out.println(i + ": " + this.tablica[i]);
        }
    }

    public int szukajPierwszy(int szukana) {
        for (int i = 0; i < rozmiar; i++) {
            if (this.tablica[i] == szukana) {
                return i;
            }
        }
        return -1;
    }

    public int wyswietlNieparzyste() {
        int licznik = 0;
        for (int i = 0; i < rozmiar; i++) {
            if (this.tablica[i] % 2 != 0) {
                System.out.println(this.tablica[i]);
                licznik++;
            }
        }
        return licznik;
    }

    public double obliczSrednia() {
        int suma = 0;
        for (int i = 0; i < rozmiar; i++) {
            suma += this.tablica[i];
        }
        return (double) suma / this.rozmiar;
    }
}

public class Main {
    public static void main(String[] args) {
        operacje mojeOperacje = new operacje(25);

        System.out.println("--- Wszystkie elementy tablicy ---");
        mojeOperacje.wyswietlTablice();

        System.out.println("\n--- Wyszukiwanie elementu ---");
        int szukanaWartosc = 42;
        int indeks = mojeOperacje.szukajPierwszy(szukanaWartosc);
        if (indeks != -1) {
            System.out.println("Wyszukano wartość " + szukanaWartosc + " na indeksie: " + indeks);
        }

        System.out.println("\n--- Elementy nieparzyste ---");
        int iloscNieparzystych = mojeOperacje.wyswietlNieparzyste();
        System.out.println("Ilość liczb nieparzystych wynosi: " + iloscNieparzystych);

        System.out.println("\n--- Średnia arytmetyczna ---");
        double srednia = mojeOperacje.obliczSrednia();
        System.out.println("Średnia wartość liczb w tablicy to: " + srednia);
    }
}
