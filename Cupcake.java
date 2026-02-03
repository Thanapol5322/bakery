public class Cupcake extends Bakery{
    int piece;

    public Cupcake(int piece, String flavor,double unitlPirce){
        super(flavor,unitlPirce);
        this.piece = piece;
    }
    public boolean isPackingBox() {
        return this.piece >= 6;
    }
    public int getBoxNumber(){
        if(isPackingBox()){
            return this.piece / 6;
        }
        return 0;
    }
    public int getBagNumer(){
        return this.piece % 6;
    }
    @Override
    public int getPackingCost(){
        if(isPackingBox())
            return getBoxNumber() * super.getPackingCost();
        return 0;
    }
    @Override
    public double calculateTotalPrice(){
        return (getUntilPrice() *this.piece) + getPackingCost() + (getBagNumer()* 0.5);
    }
    public String toString(){
        return super.toString()+
                "\nCup cake ( " + getFavor() + ") with " +
                (isPackingBox() ? getBoxNumber() + "Box " : "") + getBagNumer() + "Bag"+
                "\nTotal price of Cup cake = " + (getUntilPrice() * this.piece);
    }
}
