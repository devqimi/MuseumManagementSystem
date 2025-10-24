public class Museum{
    private String visitorName;
    private String visitorID;
    private int visitorAge;
    private String visitorPhone;
    private double ticketPrice;
    private boolean membership;
    private String visitDate;
    private char exhibitType;
    public Museum(String a, String b, int c, String d, double e, boolean f, String g, char h){
        visitorName = a;
        visitorID = b;
        visitorAge = c;
        visitorPhone = d;
        ticketPrice = e;
        membership = f;
        visitDate = g;
        exhibitType = h;
    }
    public void setVisitorName(String setVisitorName){visitorName = setVisitorName;}
    public void setVisitorID(String setVisitorID){visitorID = setVisitorID;}
    public void setVisitorAge(int setVisitorAge){visitorAge = setVisitorAge;}
    public void setVisitorPhone(String setVisitorPhone){visitorPhone = setVisitorPhone;}
    public void setTicketPrice(double setTicketPrice){ticketPrice = setTicketPrice;}
    public void setMembership(boolean setMembership){membership = setMembership;}
    public void setVisitDate(String setVisitDate){visitDate = setVisitDate;}
    public void setExhibitType(char setExhibitType){exhibitType = setExhibitType;}
    public String getVisitorName(){return visitorName;}
    public String getVisitorID(){return visitorID;}
    public int getVisitorAge(){return visitorAge;}
    public String getVisitorPhone(){return visitorPhone;}
    public double getTicketPrice(){return ticketPrice;}
    public boolean getMembership(){return membership;}
    public String getVisitDate(){return visitDate;}
    public char getExhibitType(){return exhibitType;}
    public double calcTotalPrice(){
        double total = 0.0;
        
        if(membership){
            total = ticketPrice * 0.85;
        }else{
            total = ticketPrice;
        }
        return total;
    }
    public String toString(){
        return "\nVisitor Name: " + visitorName +
                "\nVisitor ID: " + visitorID +
                "\nVisitor Age: " + visitorAge + " years old" +
                "\nVisitor's Phone Number : " + visitorPhone +
                "\nTicket Price : RM" + ticketPrice +
                "\nMembership : " + membership +
                "\nVisit Date : " + visitDate +
                "\nExhibit Type : " + exhibitType;
    }
}