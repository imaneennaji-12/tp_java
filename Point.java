public class Point{
    char nom;
    double abscisse;
    public void initialiser(char a,double abscisse){
        this.nom=a;
        this.abscisse=abscisse;
    }
    public void initialiser(Point p){
        this.nom=p.nom;
        this.abscisse=p.abscisse;
    }
    public void imprimer(){
        System.out.println("Nom:"+nom);
        System.out.println("abscisse:"+abscisse);
    }
    public void translate(double v){
       this.abscisse=this.abscisse+v;
    }
}
