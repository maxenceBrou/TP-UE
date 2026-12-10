import clavier.In;

public class Ihm {

    public static OrgaPaysUE gestion = new OrgaPaysUE();

    public static void main(String[] args) {

        do {
            System.out.println("Menu des Pays de L'Union-Européenne :");
            System.out.println("[1] Liste des Pays par ordre Alphabétique");
            System.out.println("[2] Liste des Pays par ordre Alphabétique des Capitales");
            System.out.println("[3] Liste des Pays par ordre croissant du nombre d'habitants");
            System.out.println("[4] Liste des Pays par ordre croissant de la superficie");
            System.out.println("[5] Liste des Pays par ordre croissant d'année d'adhésion");
            System.out.println("[6] Liste des Pays par ordre croissant en densité");
            System.out.println("[7] Le Pays de L'Union Européenne le plus peuplé");
            System.out.println("[8] Le Pays de L'Union Européenne avec la plus grande superficie");
            System.out.println("[9] La superficie totale de  l'Union Européenne");
            System.out.println("[10] Le nombre d'habitants totale de l'Union Européenne");
            System.out.println("[11] La densité de l'Union Européenne");
            switch (In.readInteger()) {
                case 1:
                    gestion.sortNom();
                    lister();
                    break;
                case 2:
                    gestion.sortCapitale();
                    lister();
                    break;
                case 3:
                    gestion.sortNbrHabitant();
                    lister();
                    break;
                case 4:
                    gestion.sortSuperficie();
                    lister();
                    break;
                case 5:
                    gestion.sortAnneeAdhesion();
                    lister();
                    break;
                case 6:
                    gestion.sortDensite();
                    lister();
                    break;
                case 7:
                    gestion.sortNbrHabitant();
                    System.out.print("Le pays le plus peuplé est : " + gestion.pays[26].getNom() + " avec " + (gestion.pays[26].getNbrHabitant()) + " millions d'habitant");
                    break;
                case 8:
                    gestion.sortSuperficie();
                    System.out.println("Le pays avec la plus grande superficie est: " + gestion.pays[26].getNom() + " avec " + gestion.pays[26].getSuperficie() + " km²");
                    break;
                case 9:
                    System.out.println("L'Union Européenne a une superficie totale de: " + gestion.superficieTotal() + " km²");
                    break;
                case 10:
                    System.out.printf("%s %.2f %s", "L'Union Européenne a une population totale de: ", gestion.habitantTotal(), " millions d'habitants\n");
                    break;
                case 11:
                    System.out.printf("%s %.1f %s", "L'Union Européenne a une densité de: ", gestion.densiteTotal(), " habitants par km²\n");
                    break;
            }
            System.out.println();
        } while (true);
    }

    public static void lister() {
        System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
        System.out.println("_".repeat(100));
        for (int i = 0; i < 27; i++) {
            System.out.println(gestion.pays[i].toString());

        }
    }
}
