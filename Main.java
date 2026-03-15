public class Main {
    public static void main(String[] args) {
        /**Personne p1 = new Personne();
        p1.initialiser( "AB123456", "Dupont", "Ali", "ali.dupont@email.com", 20);
        p1.afficherPersonne();**/
        Point pt1=new Point();
        pt1.initialiser('a', 2.00);
        pt1.imprimer();
        pt1.translate(2);
        pt1.imprimer();
        Point2 pt2=new Point2('b',4.00 );
        pt2.imprimer();
        pt2.translate(5);
        pt2.imprimer();
    }
}