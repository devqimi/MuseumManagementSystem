import java.util.*;
import java.io.*;
import java.util.Scanner;
public class LLMuseum{
    public static void main(String[] args) throws Exception{
        try{
            String data = null;
            BufferedReader br = new BufferedReader(new FileReader("inputFile.txt"));
            LinkedList<Museum>ll = new LinkedList<Museum>();
            Scanner scan = new Scanner(System.in);
            
            System.out.println("============MUSEUM MANAGEMENT SYSTEM============");
            System.out.println("============LinkedList Application==============");
            System.out.println();
            
            // a)inserting data into linked list.
            while((data = br.readLine())!= null){
                StringTokenizer st = new StringTokenizer(data,",");
                String visitorName = st.nextToken();
                String visitorID = st.nextToken();
                int visitorAge = Integer.parseInt(st.nextToken());
                String visitorPhone = st.nextToken();
                double ticketPrice = Double.parseDouble(st.nextToken());
                boolean membership = Boolean.parseBoolean(st.nextToken());
                String visitDate = st.nextToken();
                char exhibitType = st.nextToken().charAt(0);
                
                Museum m = new Museum(visitorName, visitorID, visitorAge, visitorPhone, ticketPrice, membership, visitDate, exhibitType);
                ll.insertAtBack(m);
            }
            
            // b)searching
            System.out.println("Enter visitor ID to search:");
            String searchID = scan.nextLine();
            Museum searchM = ll.getHead();
            boolean found = false;
            
            while(searchM != null){
                if(searchM.getVisitorID().equals(searchID)){
                    System.out.println(searchM.toString());
                    found = true;
                    break;
                }
                searchM = ll.getNext();
            }
            
            if(!found){
                System.out.println("No record found !!");
            }
            
            // c)sorting
            //sort the linked list based on age
            int num = 1;
            System.out.println();
            System.out.println("Unsorted customer records...");
            System.out.println();
            Museum mus = ll.getHead();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(mus != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", mus.getVisitorName(), mus.getVisitorID(),mus.getVisitorAge(), mus.getVisitorPhone(), String.format("%.2f", mus.getTicketPrice()), mus.getMembership(), mus.getVisitDate(), mus.getExhibitType()));
                mus = ll.getNext();
            }
            
            Museum[] objM = new Museum[30];
            Museum removeM = ll.removeFirst();
            
            for(int i = 0; i < 30; i++){
                objM[i] = removeM;
                removeM = ll.removeFirst();
            }
            
            int n = objM.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (objM[j].getVisitorAge() > objM[j + 1].getVisitorAge()) {
                    Museum temp = objM[j];
                    objM[j] = objM[j + 1];
                    objM[j + 1] = temp;
                    }
                }
            }
            
            for(int i = 0; i < objM.length; i++){
                if(objM[i] != null)
                    ll.insertAtBack(objM[i]);
            }
            
            num = 1;
            System.out.println();            
            System.out.println("Sorted customer records...");
            System.out.println();
            Museum sMus = ll.getHead();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            while(sMus != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", sMus.getVisitorName(), sMus.getVisitorID(), sMus.getVisitorAge(), sMus.getVisitorPhone(), String.format("%.2f", sMus.getTicketPrice()), sMus.getMembership(), sMus.getVisitDate(), sMus.getExhibitType()));
                sMus = ll.getNext();
            }
            
            // d)removal
            //remove data from list and insert it to different list
            LinkedList<Museum>paintingList = new LinkedList<Museum>();
            LinkedList<Museum>sculptureList = new LinkedList<Museum>();
            
            Museum e = ll.removeFirst();
            while(e != null){
                if(e.getExhibitType() == 'P'){
                    paintingList.insertAtBack(e);
                }else{
                    sculptureList.insertAtBack(e);
                }
                e = ll.removeFirst();
            }
            
            System.out.println();
            System.out.println("Visitors record in Painting List:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            Museum paint = paintingList.getHead();
            while(paint != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", paint.getVisitorName(), paint.getVisitorID(), paint.getVisitorAge(), paint.getVisitorPhone(), String.format("%.2f", paint.getTicketPrice()), paint.getMembership(), paint.getVisitDate(), paint.getExhibitType()));
                paint = paintingList.getNext();
            }
            
            System.out.println();
            System.out.println("Visitors record in Sculpture List:");
            System.out.println();
            
            System.out.println("==============================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type"));
            System.out.println("==============================================================================================================================");
            
            num = 1;
            Museum sculpture = sculptureList.getHead();
            while(sculpture != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-12s|", sculpture.getVisitorName(), sculpture.getVisitorID(), sculpture.getVisitorAge(), sculpture.getVisitorPhone(), String.format("%.2f", sculpture.getTicketPrice()), sculpture.getMembership(), sculpture.getVisitDate(), sculpture.getExhibitType()));
                sculpture = sculptureList.getNext();
            }
            
            System.out.println();
            System.out.println("Painting List size: " + paintingList.size());
            System.out.println("Sculpture List size: " + sculptureList.size());
            
            // e)update
            //to update visitor’s age based on visitor’s name
            System.out.println();
            System.out.println("Enter a visitor's name: ");
            String searchName = scan.nextLine();
            found = false;
            
            Museum searchPaint = paintingList.getHead();
            while(searchPaint != null){
                if(searchPaint.getVisitorName().equals(searchName)){
                    System.out.println("Update Phone Number: ");
                    String updatePhoneNumber = scan.nextLine();
                    System.out.println();
                    System.out.println("Visitor record before update:");
                    System.out.println(searchPaint.toString());
                    searchPaint.setVisitorPhone(updatePhoneNumber);
                    System.out.println();
                    System.out.println("Visitor record after update:");
                    System.out.println(searchPaint.toString());
                    found = true;
                    break;
                }
                searchPaint = paintingList.getNext();
            }
            
            Museum searchSculpt = sculptureList.getHead();
            while(searchSculpt != null){
                if(searchSculpt.getVisitorName().equals(searchName)){
                    System.out.println("Update Phone Number: ");
                    String updatePhoneNumber = scan.nextLine();
                    System.out.println();
                    System.out.println("Visitor record before update:");
                    System.out.println(searchSculpt.toString());
                    searchSculpt.setVisitorPhone(updatePhoneNumber);
                    System.out.println();
                    System.out.println("Visitor record after update:");
                    System.out.println(searchSculpt.toString());
                    found = true;
                    break;
                }
                searchSculpt = sculptureList.getNext();
            }
            
            if(!found){
                System.out.println("No record found!");
            }
            // f) calculating total price for each object
            
            Museum paintObj = paintingList.getHead();
            System.out.println();
            System.out.println("Total price for each visitors for Painting Exhibit.");
            System.out.println();
            
            System.out.println("==================================================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type","Total Price(RM)"));
            System.out.println("==================================================================================================================================================");
            
            while(paintObj != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|", paintObj.getVisitorName(), paintObj.getVisitorID(), paintObj.getVisitorAge(), paintObj.getVisitorPhone(), String.format("%.2f", paintObj.getTicketPrice()), paintObj.getMembership(), paintObj.getVisitDate(), paintObj.getExhibitType(), String.format("%.2f", paintObj.calcTotalPrice())));
                paintObj = paintingList.getNext();
            }
            
            Museum sculptureObj = sculptureList.getHead();
            System.out.println();
            System.out.println("Total price for each visitors for Sculpture Exhibit.");
            System.out.println();
            
            System.out.println("==================================================================================================================================================");
            System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|","Name", "ID", "Age", "Phone no.", "Price(RM)", "Membership", "Visit Date", "Exhibit Type","Total Price(RM)"));
            System.out.println("==================================================================================================================================================");
            
            while(sculptureObj != null){
                System.out.println(String.format("|%-30s|%-12s|%-5s|%-20s|%-10s|%-13s|%-15s|%-14s|%-17s|", sculptureObj.getVisitorName(), sculptureObj.getVisitorID(), sculptureObj.getVisitorAge(), sculptureObj.getVisitorPhone(), String.format("%.2f", sculptureObj.getTicketPrice()), sculptureObj.getMembership(), sculptureObj.getVisitDate(), sculptureObj.getExhibitType(), String.format("%.2f", sculptureObj.calcTotalPrice())));
                sculptureObj = sculptureList.getNext();
            }
        }catch(Exception e) {System.err.println(e.getMessage());}
    }
}