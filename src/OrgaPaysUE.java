import java.util.ArrayList;

public class OrgaPaysUE {

    private Pays_UE[] pays = new Pays_UE[27];

    public OrgaPaysUE() {
        pays[0] = new Pays_UE("Allemagne", "Berlin", 83467117, 357569, 1958);
        pays[1] = new Pays_UE("Autriche", "Vienne", 9215956, 83887, 1995);
        pays[2] = new Pays_UE("Belgique", "Bruxelles", 11955308, 30667, 1958);
        pays[3] = new Pays_UE("Bulgarie", "Sofia", 6423207, 110996, 2007);
        pays[4] = new Pays_UE("Chypre", "Nicosie", 996571, 9253, 2004);
        pays[5] = new Pays_UE("Croatie", "Zagreb", 3876002, 56594, 2013);
        pays[6] = new Pays_UE("Danemark", "Copenhague", 6025603, 42925, 1973);
        pays[7] = new Pays_UE("Espagne", "Madrid", 49590099, 505983, 1986);
        pays[8] = new Pays_UE("Estonie", "Tallinn", 1360745, 45336, 2004);
        pays[9] = new Pays_UE("Finlande", "Helsinki", 5652881, 338363, 1995);
        pays[10] = new Pays_UE("France", "Paris", 69112309, 638475, 1958);
        pays[11] = new Pays_UE("Grèce", "Athènes", 10366586, 131694, 2001);
        pays[12] = new Pays_UE("Hongrie", "Budapest", 9488428, 93012, 2004);
        pays[13] = new Pays_UE("Irlande", "Dublin", 5510565, 69947, 1973);
        pays[14] = new Pays_UE("Italie", "Rome", 58942828, 302073, 1958);
        pays[15] = new Pays_UE("Lettonie", "Riga", 1845096, 64594, 2004);
        pays[16] = new Pays_UE("Lituanie", "Vilnius", 2887592, 65284, 2004);
        pays[17] = new Pays_UE("Luxembourg", "Luxembourg", 690959, 2595, 1958);
        pays[18] = new Pays_UE("Malte", "La Valette", 588254, 316, 2004);
        pays[19] = new Pays_UE("Pays-Bas", "Amsterdam", 18130208, 37391, 1958);
        pays[20] = new Pays_UE("Pologne", "Varsovie", 36332765, 311928, 2004);
        pays[21] = new Pays_UE("Portugal", "Lisbonne", 11424031, 92226, 1986);
        pays[22] = new Pays_UE("Roumanie", "Bucarest", 19041322, 238398, 2007);
        pays[23] = new Pays_UE("Slovaquie", "Bratislava", 5409407, 49035, 2004);
        pays[24] = new Pays_UE("Slovénie", "Ljubljana", 2135107, 20273, 2004);
        pays[25] = new Pays_UE("Suède", "Stockholm", 10605529, 447424, 1995);
        pays[26] = new Pays_UE("Tchéquie", "Prague", 10915839, 78871, 2004);
    }
    public Pays_UE[] buffer = new Pays_UE[1];


    public Pays_UE[] sortNom() {
        boolean flag = true;
        System.out.println();
        for (int i = 0; i < pays.length; i++) {
            for (int j = 0; j < pays[j].getNom().length() - 1 - i; j++) {
                if (pays[j].getNom().compareTo(pays[j].getNom().substring(j)) < 0) {
                    buffer[0] = pays[j];
                    pays[j] = pays[j + 1];
                    pays[j + 1] = buffer[0];
                    flag = false;
                }
            }
            if (flag) {
                break;
            }
        }
        return pays;
    }


    public Pays_UE[] getPays() {
        return pays;
    }

    public Pays_UE[] sortCapitale() {
        boolean flag = true;
        System.out.println();
        for (int i = 0; i < pays.length; i++) {
            for (int j = 0; j < pays[j].getCapitale().length() - 1 - i; j++) {
                if (pays[j].getCapitale().charAt(j) > pays[j + 1].getCapitale().charAt(j)) {
                    pays[28] = pays[j];
                    pays[j] = pays[j + 1];
                    pays[j + 1] = pays[28];
                    flag = false;
                }
                if (flag) {
                    break;
                }
            }
        }
        return pays;
    }

    public Pays_UE[] sortNbrHabitant() {
        boolean flag = true;
        for (int i = 0; i < pays.length; i++) {
            if (pays[i].getNbrHabitant() > pays[i + 1].getNbrHabitant()) {
                pays[28] = pays[i];
                pays[i] = pays[i + 1];
                pays[i + 1] = pays[28];
                flag = false;
            }
            if (flag) {
                break;
            }
        }
        return pays;
    }

    public Pays_UE[] sortSuperficie() {
        boolean flag = true;
        for (int i = 0; i < pays.length; i++) {
            if (pays[i].getSuperficie() > pays[i + 1].getSuperficie()) {
                pays[28] = pays[i];
                pays[i] = pays[i + 1];
                pays[i + 1] = pays[28];
                flag = false;
            }
            if (flag) {
                break;
            }
        }
        return pays;
    }

    public Pays_UE[] sortAnneeAdhesion() {
        boolean flag = true;
        for (int i = 0; i < pays.length; i++) {
            if (pays[i].getAnneeAdhesion() > pays[i + 1].getAnneeAdhesion()) {
                pays[28] = pays[i];
                pays[i] = pays[i + 1];
                pays[i + 1] = pays[28];
                flag = false;
            }
            if (flag) {
                break;
            }
        }
        return pays;
    }

    public Pays_UE[] sortDensite() {
        boolean flag = true;
        for (int i = 0; i < pays.length; i++) {
            if (pays[i].getDensite() > pays[i + 1].getDensite()) {
                pays[28] = pays[i];
                pays[i] = pays[i + 1];
                pays[i + 1] = pays[28];
                flag = false;
            }
            if (flag) {
                break;
            }
        }
        return pays;
    }

    public void setPays(Pays_UE[] pays) {
        this.pays = pays;
    }
}
