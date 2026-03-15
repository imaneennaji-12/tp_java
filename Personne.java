public class Personne {
    String CIN;
    String Nom;
    String Prenom;
    String email;
    int age;
    public void initialiser(String CIN,String nom,String prenom,String email,int age){
        this.CIN=CIN;
        this.Nom=nom;this.Prenom=prenom;this.email=email;this.age=age;
    }
    public void afficherPersonne(){
        System.out.println("CIN:"+CIN);
        System.out.println("Nom:"+Nom);
        System.out.println("Prenom:"+Prenom);
        System.out.println("email:"+email);
        System.out.println("age:"+age);
    }
}

 
