import java.io.Serializable;

public class Hund extends Djur implements Dresserad {
    // Konstruktor
    public Hund(double vikt, int energi){
        super(vikt, energi);
        this.vikt=5;
        this.energi=20000;
    }

    // Överskuggar läte metoden
    @Override
    public String läte(){
        return "Vofff";
    }

    // Metod
    public void Spåra(String bytet){
        IO.println("spårar " + bytet);
    }

    public void sitt(){
        IO.println("Sitt!");
    }

    public void apport(){
        IO.println("Apport!");
    }

    public void kom(){
        IO.println("Kom!");
    }
}
