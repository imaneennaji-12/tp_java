public class Point2 {
    char nom;
    double abscisse;
    public Point2(char a,double abscisse){
        this.nom=a;
        this.abscisse=abscisse;
    }
   
    public void imprimer(){
        System.out.println("Nom:"+nom);
        System.out.println("abscisse:"+abscisse);
    }
    public void translate(double v){
       this.abscisse=this.abscisse+v;
    }
}
