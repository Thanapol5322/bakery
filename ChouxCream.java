public class ChouxCream extends Bakery{
    private int Cream_picec;
    private String addTopping;

    public ChouxCream(int picec,String flavor,double unitprice){
        super(flavor,unitprice);
        this.Cream_picec = picec;

    }
    public int getCream_picec(){
        return this.Cream_picec=Cream_picec;
    }
    public String getAddTopping(){
        return this.addTopping;
    }
    @Override
    public double calculateTotalPrice(){
        return (getUntilPrice() *this.Cream_picec) + getPackingCost();
    }
    public String toString(){
        return super.toString()+
                "\n" + getFavor()+
                "\nTotal price of ChouxCream = " + (getUntilPrice()) * this.Cream_picec;

    }





}
