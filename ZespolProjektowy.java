import java.util.ArrayList;

public class ZespolProjektowy {

    private String nazwaProjektu;
    private ArrayList<Pracownik> pracownicy;

    public ZespolProjektowy(String nazwaProjektu) {
        this.nazwaProjektu = nazwaProjektu;
        this.pracownicy = new ArrayList<>();
    }

    public void dodajPracownika(Pracownik pracownik) {
        pracownicy.add(pracownik);
    }

    public void wypiszSkladZespolu() {

        System.out.println("=== ZESPÓŁ PROJEKTOWY ===");
        System.out.println("Projekt: " + nazwaProjektu);

        for (Pracownik pracownik : pracownicy) {
            System.out.println(pracownik);
        }
    }

    public double policzLacznyKoszt() {

        double suma = 0;

        for (Pracownik pracownik : pracownicy) {
            suma += pracownik.obliczKosztMiesieczny();
        }

        return suma;
    }

    public Pracownik znajdzPoId(String idPracownika) {

        for (Pracownik pracownik : pracownicy) {

            if (pracownik.pobierzIdPracownika().equals(idPracownika)) {
                return pracownik;
            }
        }

        return null;
    }

    public void wypiszProgramistow() {

        System.out.println("=== PROGRAMIŚCI ===");

        for (Pracownik pracownik : pracownicy) {

            if (pracownik instanceof Programista) {
                System.out.println(pracownik);
            }
        }
    }
}