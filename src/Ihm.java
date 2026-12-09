import clavier.In;

public class Ihm {


    public static void main(String[] args) {
        OrgaPaysUE gestion = new OrgaPaysUE();

        System.out.println("Menu des Pays de L'Union-Européenne :");
        System.out.println("[1] Liste des Pays par ordre Alphabétique");
        System.out.println("[2] Liste des Pays par ordre Alphabétique des Capitales");
        System.out.println("[3] Liste des Pays par ordre croissant du nombre d'habitants");
        System.out.println("[4] Liste des Pays par ordre croissant de la superficie");
        System.out.println("[5] Liste des Pays par ordre croissant d'année d'adhésion");
        System.out.println("[6] Liste des Pays par ordre croissant en densité");
        System.out.println("[7] Le Pays de L'Union Européenne le plus peuplé");
        System.out.println("[8] Le Pays de L'Union Européenne avec la plus grande superficie");
        switch (In.readInteger()) {
            case 1:
                gestion.sortNom();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 2:
                gestion.sortCapitale();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 3:
                gestion.sortNbrHabitant();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 4:
                gestion.sortSuperficie();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 5:
                gestion.sortAnneeAdhesion();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 6:
                gestion.sortDensite();
                System.out.println("Pays \t\t Capitale \t\t Nombre d'habitant\t Superficie \t\t Année d'adhésion \t Densité");
                System.out.println("_".repeat(100));
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());

                }
                break;
            case 7:
                gestion.sortNbrHabitant();
                System.out.print("Le pays le plus peuplé est : " + gestion.pays[26].getNom() + " avec " + (gestion.pays[26].getNbrHabitant()) + " millions d'habitant");
                break;
            case 8:
                gestion.sortSuperficie();
                System.out.println("Le pays avec la plus grande superficie est: " + gestion.pays[26].getNom() + " avec " + gestion.pays[26].getSuperficie() + " km²");
                break;

        }
        System.out.println();
    }
}
