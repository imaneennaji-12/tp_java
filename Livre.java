public class Livre {
    String titre;
    String auteur;
    int nombrePage;
    double prix;
    boolean prixFixe;
    public Livre(String titre, String auteur,int nombrePage){
        this.titre = titre;
        this.auteur = auteur;
        this.nombrePage = nombrePage;
        this.prix = -1;
        this.prixFixe = false;
    };
    public Livre(String titre, String auteur, int nombrePage, double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.nombrePage = nombrePage;

        if (prix >= 0) {
            this.prix = prix;
            this.prixFixe = true;
        } else {
            this.prix = -1;
            this.prixFixe = false;
        }
    }
    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }

    public int getNombrePage() {
        return nombrePage;
    }

    public double getPrix() {
        return prix;
    }
    public void setTitre(String titre) {
        this.titre = titre;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public void setNombrePage(int nombrePage) {
        this.nombrePage = nombrePage;
    }
    public void setPrix(double prix) {

        if (prixFixe) {
            System.out.println("Erreur");
            return;
        }

        if (prix < 0) {
            System.out.println("Erreur");
            return;
        }

        this.prix = prix;
        this.prixFixe = true;
    }
    public boolean prixFixe() {
        return prixFixe;
    }

    // comparer deux livres
    public int compare(Livre l) {

        if (this.nombrePage == l.nombrePage) {
            return 0;
        }

        if (this.nombrePage > l.nombrePage) {
            return 1;
        }

        return -1;
    }
     public String toString() {

        if (prix == -1) {
            return "Titre: " + titre +
                    ", Auteur: " + auteur +
                    ", Pages: " + nombrePage +
                    ", Prix: Prix pas encore donne";
        }

        return "Titre: " + titre +
                ", Auteur: " + auteur +
                ", Pages: " + nombrePage +
                ", Prix: " + prix;
    }
}

