public abstract class Djur {
    protected double vikt;
    protected int energi;
    protected boolean lever;
    protected static int antalDjur;

    // Konstruktor
    public Djur(double vikt, int energi){
        if (vikt < 0 || energi < 0) {throw new IllegalArgumentException("Vikt och energi ska vara positiva tal");}
        else{
            this.vikt=vikt;
            this.energi=energi;
            this.lever = true;
            antalDjur++;
        }
    }

    // Metoder
    public void äta(int energi){
        this.energi += energi;
    }

    public void spring(int meter){
        this.energi -= meter*vikt;
        if (energi < 0) {
            lever = false;
        }
    }

    public  String läte(){
        return "Buuuuu";   
    }
}
