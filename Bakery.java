public class Bakery {
    private String flavor;
    private double unitlPrice;
    private int packingCost = 5;

    public Bakery(String flavor,double untilPrice){
        this.flavor = flavor;
        this.unitlPrice = unitlPrice;

    }
    public Bakery(){
        this("",.0);
    }
    public String getFavor(){
        return this.flavor;
    }
    public double getUntilPrice(){
        return this.unitlPrice;
    }
    public int getPackingCost(){
        return this.packingCost;
    }
    public double calculateTotalPrice() {
        return unitlPrice + packingCost;
    }
    public String toString(){
        return "Thank you for you order";
    }
}
