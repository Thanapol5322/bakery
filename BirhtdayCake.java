public class BirhtdayCake extends Bakery {
    private String message;
    private double pound;

    public BirhtdayCake (String message, double pound,String flavor, double untilPrice){
        super(flavor,untilPrice);
        this.message = message;
        this.pound = pound;


    }
    public String getMessage(){
        return this.message = message;
    }
    public void changeMessage(String new_message){
        this.message = new_message;
    }
    @Override
    public int getPackingCost(){
        if(this.pound >=3)
            return 10;
        return super.getPackingCost();
    }
    @Override
    public double calculateTotalPrice(){
        return (getUntilPrice() * this.pound) + getPackingCost();
    }
    public String toString(){
        return super.toString()+
                "\n" + getFavor() + "BirhtdayCake" + this.message + ")"
                +"\nTotal price of Birtday cake + " + (getUntilPrice() * this.pound);
    }

}
