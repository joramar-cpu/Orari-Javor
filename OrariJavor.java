import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class OrariJavor {

    enum Kategoria {
        MESIMI, PUSHIMI, ARGETIMI, SPORTI, TJETER
    }

    static class Aktiviteti {
        private final DayOfWeek dita;
        private final LocalTime fillimi;
        private final LocalTime mbarimi;
        private final String pershkrimi;
        private final Kategoria kategoria;

        Aktiviteti(DayOfWeek dita, LocalTime fillimi, LocalTime mbarimi,
                   String pershkrimi, Kategoria kategoria) {
            if (!mbarimi.isAfter(fillimi)) {
                throw new IllegalArgumentException("Ora e mbarimit duhet te jete pas fillimit.");
            }
            this.dita = dita;
            this.fillimi = fillimi;
            this.mbarimi = mbarimi;
            this.pershkrimi = pershkrimi;
            this.kategoria = kategoria;
        }

        DayOfWeek getDita() { return dita; }
        LocalTime getFillimi() { return fillimi; }
        LocalTime getMbarimi() { return mbarimi; }
        Kategoria getKategoria() { return kategoria; }

        boolean mbivendoset(Aktiviteti tjetri) {
            return dita == tjetri.dita
                    && fillimi.isBefore(tjetri.mbarimi)
                    && tjetri.fillimi.isBefore(mbarimi);
        }

        @Override
        public String toString() {
            return fillimi + " - " + mbarimi + "  " + pershkrimi + " [" + kategoria + "]";
        }
    }

    private final List<Aktiviteti> aktivitetet = new ArrayList<>();

    public boolean shtoAktivitet(DayOfWeek dita, String fillimi, String mbarimi,
                                 String pershkrimi, Kategoria kategoria) {
        Aktiviteti i_ri = new Aktiviteti(dita, LocalTime.parse(fillimi),
                LocalTime.parse(mbarimi), pershkrimi, kategoria);
        for (Aktiviteti a : aktivitetet) {
            if (a.mbivendoset(i_ri)) {
                System.out.println("Nuk u shtua (mbivendoset me: " + a + ")");
                return false;
            }
        }
        aktivitetet.add(i_ri);
        return true;
    }

    public void fshijDiten(DayOfWeek dita) {
        aktivitetet.removeIf(a -> a.getDita() == dita);
    }

    public List<Aktiviteti> aktivitetetEDites(DayOfWeek dita) {
        List<Aktiviteti> rezultati = new ArrayList<>();
        for (Aktiviteti a : aktivitetet) {
            if (a.getDita() == dita) rezultati.add(a);
        }
        rezultati.sort(Comparator.comparing(Aktiviteti::getFillimi));
        return rezultati;
    }

    public double oretSipasKategorise(Kategoria k) {
        long minuta = 0;
        for (Aktiviteti a : aktivitetet) {
            if (a.getKategoria() == k) {
                minuta += java.time.Duration.between(a.getFillimi(), a.getMbarimi()).toMinutes();
            }
        }
        return minuta / 60.0;
    }

    private static String emriIDites(DayOfWeek d) {
        switch (d) {
            case MONDAY:    return "E Hene";
            case TUESDAY:   return "E Marte";
            case WEDNESDAY: return "E Merkure";
            case THURSDAY:  return "E Enjte";
            case FRIDAY:    return "E Premte";
            case SATURDAY:  return "E Shtune";
            default:        return "E Diel";
        }
    }

    public void shfaqOrarin() {
        System.out.println("===== ORARI JAVOR =====");
        for (DayOfWeek d : DayOfWeek.values()) {
            System.out.println("\n" + emriIDites(d) + ":");
            List<Aktiviteti> lista = aktivitetetEDites(d);
            if (lista.isEmpty()) {
                System.out.println("  (asnje aktivitet)");
            } else {
                for (Aktiviteti a : lista) System.out.println("  " + a);
            }
        }
        System.out.println("\n===== PERMBLEDHJE =====");
        for (Kategoria k : Kategoria.values()) {
            System.out.printf("%-9s %.1f ore%n", k, oretSipasKategorise(k));
        }
    }

    public static void main(String[] args) {
        OrariJavor orari = new OrariJavor();

        orari.shtoAktivitet(DayOfWeek.MONDAY, "09:00", "10:30", "Programim", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "10:30", "11:30", "Pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "11:30", "13:45", "Teori", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "13:45", "14:30", "Dreke", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "14:30", "16:00", "Analize 3", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "17:00", "18:00", "Mesim individual", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.MONDAY, "18:00", "21:00", "Kohe e lire", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.TUESDAY, "08:00", "10:00", "Mengjes dhe pergatitje", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.TUESDAY, "10:00", "12:00", "Mesim individual", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.TUESDAY, "12:00", "14:00", "Pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.TUESDAY, "14:00", "15:30", "Makro", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.TUESDAY, "15:30", "17:00", "Bazat", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.TUESDAY, "17:30", "20:00", "Argetim", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "09:00", "11:00", "Mesim individual", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "12:00", "13:30", "Analize 3", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "13:30", "14:00", "Dreke", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "14:00", "15:30", "Metod", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "15:30", "18:00", "Pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "18:00", "19:30", "Metod", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.WEDNESDAY, "20:00", "21:00", "Kohe e lire", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.THURSDAY, "08:00", "09:30", "Mengjes", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.THURSDAY, "10:30", "12:00", "Makro", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.THURSDAY, "12:00", "13:00", "Pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.THURSDAY, "13:00", "14:30", "Bazat", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.THURSDAY, "15:30", "17:00", "Perseritje", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.THURSDAY, "17:00", "21:00", "Argetim", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.FRIDAY, "09:00", "12:00", "Mesim dhe detyra", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.FRIDAY, "12:00", "14:00", "Dreke dhe pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.FRIDAY, "14:00", "16:00", "Lexim", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.FRIDAY, "17:00", "21:00", "Argetim", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.SATURDAY, "09:00", "10:00", "Mengjes", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.SATURDAY, "10:00", "12:00", "Perseritje", Kategoria.MESIMI);
        orari.shtoAktivitet(DayOfWeek.SATURDAY, "12:00", "16:00", "Kohe e lire", Kategoria.ARGETIMI);
        orari.shtoAktivitet(DayOfWeek.SATURDAY, "16:00", "18:00", "Sport", Kategoria.SPORTI);
        orari.shtoAktivitet(DayOfWeek.SATURDAY, "18:00", "22:00", "Argetim", Kategoria.ARGETIMI);

        orari.shtoAktivitet(DayOfWeek.SUNDAY, "09:00", "12:00", "Pushim", Kategoria.PUSHIMI);
        orari.shtoAktivitet(DayOfWeek.SUNDAY, "12:00", "15:00", "Kohe me familjen", Kategoria.TJETER);
        orari.shtoAktivitet(DayOfWeek.SUNDAY, "15:00", "16:00", "Pergatitje per javen e re", Kategoria.TJETER);
        orari.shtoAktivitet(DayOfWeek.SUNDAY, "16:00", "21:00", "Kohe e lire", Kategoria.ARGETIMI);

        orari.shfaqOrarin();

    }
}
}
