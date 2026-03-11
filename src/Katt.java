public class Katt extends Djur{
    //Konstruktor
    public Katt(double vikt, int energi){
        super(vikt, energi);
        this.vikt=3;
        this.energi=10000;
    }

    @Override
    public String läte(){
        return "Miiuuaoo";
    }

    public void leka(String sak){
        IO.println("leker med "+sak);
    }
}
