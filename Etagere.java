public class Etagere {

    Livre[] livres;
    int nombreLivres;
    public Etagere(int capacite) {
        livres = new Livre[capacite];
        nombreLivres = 0;
    }
    public int getCapacite() {
        return livres.length;
    }
    public int getNombreLivres() {
        return nombreLivres;
    }
    public void ajouter(Livre l) {

        if (nombreLivres == livres.length) {
            System.out.println("etagere pleine");
            return;
        }

        livres[nombreLivres] = l;
        nombreLivres++;
    }
    public Livre getLivre(int position) {

        if (position < 1 || position > nombreLivres) {
            return null;
        }

        return livres[position - 1];
    }
    public int chercher(String titre, String auteur) {

        for (int i = 0; i < nombreLivres; i++) {

            if (livres[i].getTitre().equals(titre) &&
                livres[i].getAuteur().equals(auteur)) {

                return i + 1;
            }
        }

        return 0;
    }
    public void supprimer(int position) {

        if (position < 1 || position > nombreLivres) {
            System.out.println("Position invalide");
            return;
        }

        for (int i = position - 1; i < nombreLivres - 1; i++) {
            livres[i] = livres[i + 1];
        }

        livres[nombreLivres - 1] = null;
        nombreLivres--;
    }
}