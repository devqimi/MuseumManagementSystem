import java.util.*;
import java.io.*;
import java.util.Scanner;
public class MuseumApplicationQueue{
    public static void main (String[] Args){
        try{
            String data = null;
            BufferedReader br = new BufferedReader(new FileReader("inputFile.txt"));
            Queue<Museum>museum = new Queue<Museum>();
            Scanner scan = new Scanner(System.in);
            
            System.out.println("============MUSEUM MANAGEMENT SYSTEM============");
            System.out.println("============Queue Application===================");
            
            //insertion
            while((data = br.readLine()) != null){
                StringTokenizer st = new StringTokenizer(data,",");
                String visitorName = st.nextToken();
                String visitorID = st.nextToken();
                int visitorAge = Integer.parseInt(st.nextToken());
                String visitorPhone = st.nextToken();
                double ticketPrice = Double.parseDouble(st.nextToken());
                boolean membership = Boolean.parseBoolean(st.nextToken());
                String visitDate = st.nextToken();
                char exhibitType = st.nextToken().charAt(0);

                Museum ms = new Museum(visitorName, visitorID, visitorAge, visitorPhone, ticketPrice, membership, visitDate, exhibitType);
                museum.enqueue(ms);
            }
            
            //searching
            System.out.println();
            System.out.println("Enter visitor ID: ");
            String ID = scan.nextLine();
            Queue<Museum>temp = new Queue<Museum>();
            
            while(!museum.isEmpty()){
                Museum mus = museum.dequeue();
                if(mus.getVisitorID().compareTo(ID)==0)
                {
                    System.out.println();
                    System.out.println("Record found.");
                    System.out.println(mus.toString());
                }
                temp.enqueue(mus);
            }
            
            while(!temp.isEmpty()){
                museum.enqueue(temp.dequeue());
            }
            
            //sorting
            System.out.println();
            System.out.println("Before sorting:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(!museum.isEmpty()){
               Museum mus = museum.dequeue();
               System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", mus.getVisitorName(), mus.getVisitorID(),mus.getVisitorAge(), mus.getVisitorPhone(), String.format("%.2f", mus.getTicketPrice()), mus.getMembership(), mus.getVisitDate(), mus.getExhibitType()));
               temp.enqueue(mus);
            }
            
            while(!temp.isEmpty()){
                museum.enqueue(temp.dequeue());
            }
            
            Museum[] objM = new Museum[30];
            Museum removeM = (Museum)museum.dequeue();
            
            for(int i = 0; i < 30; i++){
                objM[i] = removeM;
                removeM = (Museum)museum.dequeue();
            }
            
            int n = objM.length;
            
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (objM[j].getVisitorAge() > objM[j + 1].getVisitorAge()) {
                    Museum temps = objM[j];
                    objM[j] = objM[j + 1];
                    objM[j + 1] = temps;
                    }
                }
            }
            for(int i = 0; i < objM.length; i++){
                if(objM[i] != null)
                    museum.enqueue(objM[i]);
            }
            
            System.out.println();
            System.out.println("After sorting:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(!museum.isEmpty()){
                Museum mus = museum.dequeue();
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", mus.getVisitorName(), mus.getVisitorID(),mus.getVisitorAge(), mus.getVisitorPhone(), String.format("%.2f", mus.getTicketPrice()), mus.getMembership(), mus.getVisitDate(), mus.getExhibitType()));
                temp.enqueue(mus);
            }
            
            while(!temp.isEmpty()){
                museum.enqueue(temp.dequeue());
            }
            
            //removal
            Queue<Museum>painting = new Queue<Museum>();
            Queue<Museum>sculpture = new Queue<Museum>();
            
            while(!museum.isEmpty()){
               Museum mus = museum.dequeue();
               if(mus.getExhibitType() == 'P'){
                   painting.enqueue(mus);
               }else
                   sculpture.enqueue(mus);
            }
            
            System.out.println();
            System.out.println("Visitors name that choose painting exhibit:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(!painting.isEmpty()){
                Museum mus = painting.dequeue();
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", mus.getVisitorName(), mus.getVisitorID(),mus.getVisitorAge(), mus.getVisitorPhone(), String.format("%.2f", mus.getTicketPrice()), mus.getMembership(), mus.getVisitDate(), mus.getExhibitType()));                
                temp.enqueue(mus);
            }
            while(!temp.isEmpty()){
                painting.enqueue(temp.dequeue());
            }
            
            System.out.println();
            System.out.println("Visitors name that choose sculpture exhibit:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(!sculpture.isEmpty()){
                Museum mus = sculpture.dequeue();
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", mus.getVisitorName(), mus.getVisitorID(),mus.getVisitorAge(), mus.getVisitorPhone(), String.format("%.2f", mus.getTicketPrice()), mus.getMembership(), mus.getVisitDate(), mus.getExhibitType()));
                temp.enqueue(mus);
            }
            while(!temp.isEmpty()){
                sculpture.enqueue(temp.dequeue());
            }
            
            System.out.println();
            System.out.println("Painting Queue size: " + painting.size());
            System.out.println("Sculpture Queue size: " + sculpture.size());
            System.out.println();
            
            //update
            
            System.out.println("Enter name: ");
            String name = scan.nextLine();
            boolean found = false;
            
            while(!painting.isEmpty()){
                Museum mu = painting.dequeue();
                if(mu.getVisitorName().compareTo(name) == 0){
                    System.out.println("Update Phone Number: ");
                    String updatePhoneNumber = scan.nextLine();
                    System.out.println();
                    System.out.println("Visitor record before update:");
                    System.out.println(mu.toString());
                    mu.setVisitorPhone(updatePhoneNumber);
                    System.out.println();
                    System.out.println("Visitor record after update:");
                    System.out.println(mu.toString());
                    found = true;
                }
                temp.enqueue(mu);
            }
            while(!temp.isEmpty()){
                painting.enqueue(temp.dequeue());
            }
            
            while(!sculpture.isEmpty()){
                Museum mu = sculpture.dequeue();
                if(mu.getVisitorName().compareTo(name) == 0){
                    System.out.println("Update Phone Number: ");
                    String updatePhoneNumber = scan.next();
                    System.out.println();
                    System.out.println("Visitor record before update:");
                    System.out.println(mu.toString());
                    mu.setVisitorPhone(updatePhoneNumber);
                    System.out.println();
                    System.out.println("Visitor record after update:");
                    System.out.println(mu.toString());
                    found = true;
                }
                temp.enqueue(mu);
            }
            while(!temp.isEmpty()){
                sculpture.enqueue(temp.dequeue());
            }
            
            if(!found){
                System.out.println("No record found!");
            }
            
            //calculating total price for each object 
            
            System.out.println();
            System.out.println("Total price for each visitors for Painting Exhibit.");
            System.out.println();
            
            System.out.println("==================================================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type","Total Price(RM)"));
            System.out.println("==================================================================================================================================================");
            
            while(!painting.isEmpty()){
                Museum mu = painting.dequeue();
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|", mu.getVisitorName(), mu.getVisitorID(), mu.getVisitorAge(), mu.getVisitorPhone(), String.format("%.2f", mu.getTicketPrice()), mu.getMembership(), mu.getVisitDate(), mu.getExhibitType(), String.format("%.2f", mu.calcTotalPrice())));
            }

            System.out.println();
            System.out.println("Total price for each visitors for Sculpture Exhibit.");
            System.out.println();
            
            System.out.println("==================================================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type","Total Price(RM)"));
            System.out.println("==================================================================================================================================================");
            
            while(!sculpture.isEmpty()){
                Museum mu = sculpture.dequeue();
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|", mu.getVisitorName(), mu.getVisitorID(), mu.getVisitorAge(), mu.getVisitorPhone(), String.format("%.2f", mu.getTicketPrice()), mu.getMembership(), mu.getVisitDate(), mu.getExhibitType(), String.format("%.2f", mu.calcTotalPrice())));
            }
        }catch(Exception e) {System.err.println(e.getMessage());}
    }
}