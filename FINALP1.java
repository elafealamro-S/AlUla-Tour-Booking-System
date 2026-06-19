package Flap235;


import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;
/*
Final Lab Exam for Student copy
Student Name: 
Student ID: 
Section: 
Lab Instructor: 
*/
public class FINALP1 {
	
    /* Q1: Complete the classes  declarations following the UML diagram 
     *(i.e., specify Abstract classes and Inheritance Relationships).  
    تم
     */
	
    /* Q2: Override the toString method in the PrivateTour class to return all PrivateTour information 
    (e.g., TourID, Destination, Capacity, Status, and Luxury Transport ).
    تم
     */
	
    /*----------------------------------------------------------------------
    Q3:Create three ArrayLists in the main class (FINALP1) as mentioned in the Exam Form
    تم
    ------------------------------------------------------------------------*/
//Solution:
     private static ArrayList<Tour> tour = new ArrayList<Tour>();
     private static ArrayList<Customer> customer = new ArrayList<Customer>();
     private static ArrayList<Booking> booking = new ArrayList<Booking>();
   //=======================================================================
    public static void main(String[] args) throws FileNotFoundException {

        File F1 = new File("INPUT.txt");
        File F2 = new File("OUTPUT.txt");
        if (!F1.exists()) {
            System.out.println("Input file " + F1.getName() + " does not exist");
            System.exit(0);
        }
        Scanner input = new Scanner(F1);
        PrintWriter output = new PrintWriter(F2);
        output.println("\nWelcome to Al Aulla Tour Booking System!\n");
        output.println("***********************************************");

        String command;

        do {
            command = input.next();

            if (command.equalsIgnoreCase("ADD_Customer")) {
                AddCustomer(input, output);// // Reading data from the file
            } else if (command.equalsIgnoreCase("ADD_Tour")) {
                AddTour(input, output);// // Reading data from the file
            } else if (command.equalsIgnoreCase("BOOKING")) {
                Booking(input, output);// // Reading data from the file
            }
        } while (!command.equalsIgnoreCase("Quit"));

        output.println("\nThank you for using the Al Aulla Tour Booking System , Good Bye!");
        output.flush(); // immediately save in the file
        output.close(); // closing file write object
        input.close();// closing file read object
    }
     
    
    //==============================================================================
    //Q4: Implement the AddCustomer method تم
    //Customer(int CustomerID,String FisrtName,String LastName, int BirthYear, int PhoneNumber, String EmailAddress)
    public static void AddCustomer(Scanner input, PrintWriter output) {
        //Solution:
         int CustomerID = input.nextInt();
	 String FisrtName = input.next();
	 String LastName = input.next();
	 int BirthYear = input.nextInt();
	 int PhoneNumber = input.nextInt();
	 String EmailAddress = input.next();
         
         Customer newCustomer = new Customer(CustomerID , FisrtName , LastName , BirthYear , PhoneNumber , EmailAddress );
     
         customer.add(newCustomer);
         
         output.println("Customer with ID " + CustomerID + " was added successfully");
     }//end Add Customer   
    //===========================================================================
    
    
   //Q5:Implement the AddTour method

    public static void AddTour(Scanner input, PrintWriter output) {
   //Solution:
         String Type = input.next(); 
         
         int TourID = input.nextInt();
	 String Destination = input.next();
	 int Capacity = input.nextInt();
	 String Status = input.next();
         
         if(Type.equals("PrivateTour")){
             String LuxuryTransport = input.next();
                     
               //PrivateTour(int TourID,String Destination,int Capacity,String Status,String LuxuryTransport)
            PrivateTour newPrivateTour = new PrivateTour(TourID , Destination , Capacity , Status , LuxuryTransport);
            
            tour.add(newPrivateTour);
            
            output.println("PrivateTour " + TourID + " was added successfully");
         }
          
         else if(Type.equals("GroupTour")){
              String BusTransport = input.next();
              
               //GroupTour(int TourID,String Destination,int Capacity,String Status,String BusTransport)
            GroupTour newGroupTour = new GroupTour( TourID , Destination , Capacity , Status , BusTransport);
            
            tour.add(newGroupTour);
            
            output.println("GroupTour " + TourID + " was added successfully");
         }
        
   
 }// end AddTour               
 //================================================================================== 
    
    
    //Q6. Implement the Booking method 
  
    public static void Booking(Scanner input, PrintWriter output) {
           //Solution
           int Tour_ID = input.nextInt();
           int Customer_id = input.nextInt();
           
           int IndexOfTourIndex =  searchTourIndex(Tour_ID);
           int IndexOfCustomerIndex = searchCustomerIndex(Customer_id);
           
           if(IndexOfTourIndex == -1 || IndexOfCustomerIndex == -1){
               return;
           }
           
           Tour CTour = tour.get(IndexOfTourIndex);
           Customer CCustomer = customer.get(IndexOfCustomerIndex);

           if(CTour.getStatus().equals("Reserved")){
               output.println("\nUnsuccessfull Booking");
               output.println("The Tour is Reserved ");
               output.println("----------------------------------------");
               return;
           }
           
           int BNo = 1 + (int) (Math.random()*1000);
           
             // Booking(int BNo,Tour tour,Customer customer)
           Booking newBooking = new Booking(BNo , CTour , CCustomer );
           
           booking.add(newBooking);
           
           CTour.setStatus("Reserved");
           
           output.println("\nBooking with Number (" + BNo + ") was added successfully");
           output.println("----------------------------------------");
      
    } //end booking  
  //==================================================================================  
     //This method search about Tour ID and returns its index,  if tour not found it returns -1
    public static int searchTourIndex(int Tour_ID){
        int index = -1;
        for (int i = 0; i < tour.size(); i++) {
            if (tour.get(i).getTourID()== Tour_ID) {
                index= i;
            }
        } 
        return index;
    }
  //=====================================================================================  
    //This method search about customer ID and returns its index,  if customer not found it returns -1
    public static int searchCustomerIndex(int Customer_id){
        int index = -1;
        for (int i = 0; i < customer.size(); i++) {
            if (customer.get(i).getCustomerID()==Customer_id) {
                index= i;
            }
        }
        return index;
    }
  //=====================================================================================
}
