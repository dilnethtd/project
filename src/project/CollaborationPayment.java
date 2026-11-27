package project;

public class CollaborationPayment {
    private String payer;
    private double cost;
    private String description;
    BoardingMember involvedMember[];

    public CollaborationPayment(String payer, double cost, String description){
        this.payer = payer;
        this.cost = cost;
        this.description = description;
    }

    public String getPayer(){
        return payer;
    }

    public void setPayer(String payer){
        this.payer = payer;
    }

    public double getCost(){
        return cost;
    }

    public void setCost(double cost){
        this.cost = cost;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    double costDivider(double cost, BoardingMember involvedMember[]){
        return cost / involvedMember.length;
    }
}
