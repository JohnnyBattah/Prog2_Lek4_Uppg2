public class Mus extends Djur{
    public Mus(double vikt, int energi){
        super(vikt, energi);
        this.vikt=1;
        this.energi=5000;
    }

    @Override
    public String läte(){
        return "Piip";
    }

    public void klättra(){
        IO.println("Musen klättrar");
    }
}
