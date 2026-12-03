import clavier.In;

public class Ihm {


    public static void main(String[] args) {
        OrgaPaysUE gestion = new OrgaPaysUE();

        System.out.println("Menu des Pays de L'Union-Européenne :");
        System.out.println("[1] Liste des Pays par ordre Alphabétique");
        System.out.println("[2] Liste des Pays par ordre Alphabétique des Capitales");
        System.out.println("[3] Liste des Pays par ordre croissant du nombre d'habitants");
        System.out.println("[4] Liste des Pays par ordre croissant de la superficie");
        System.out.println("[5] Liste des pays par ancienneté d'adhésion");
        System.out.println("[6] Liste des Pays par ordre croissant en densité");
        switch (In.readInteger()) {
            case 1:
                gestion.sortNom();
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            case 2:
                gestion.sortCapitale();
                System.out.printf("%-12s %-12s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            case 3:
                gestion.sortNbrHabitant();
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            case 4:
                gestion.sortSuperficie();
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            case 6:
                gestion.sortAnneeAdhesion();
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            case 5:
                gestion.sortDensite();
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
            default:
                gestion.sortNom();
                System.out.println("Mauvaise saisie, Trie par défaut : Nom de Pays croissant ");
                System.out.printf("%-15s %-15s %-12s %-12s %-10s %-6s", "Pays", "Capitale", "Nombre d'habitant", "Superfici", "Année d'adhésion", "Densité\n");
                for (int i = 0; i < 27; i++) {
                    System.out.println(gestion.pays[i].toString());
                }
                break;
        }
        System.out.println();
    }

}
