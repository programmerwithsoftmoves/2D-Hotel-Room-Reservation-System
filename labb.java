package lab;
import java.util.Scanner;
public class labb {
	  public static void main(String[] args) {
		  
		  Scanner sc = new Scanner(System.in);
		  
		  boolean x = true;
		  
		  int hotel[][] = new int[7][5];
		  while (x) {
		  System.out.println("\n=== HOTEL RESERVATION SYSTEM ===");
		  System.out.println("1. View Rooms \n2.Check In \n3.Check Out \n4.Exit\n");
		  System.out.print("Enter choice: ");
		  int choice = sc.nextInt();
		  
		 
		  
		  
		  if (choice == 1) {
		  
	        for (int i = 0; i < hotel.length; i++) {
	        	
		        	System.out.print("Floor " + (hotel.length-i) + ": ");
	        	
	            for (int j = 0; j < 5; j++) {
	            	
	                System.out.print("[" + hotel[i][j] + "]");
	            }
	            
	            System.out.println();
	        }
	           
		  }
	
		  else if (choice == 2) {
			  
			  
			  System.out.println("Enter floor (1-7): ");
			  int floor = sc.nextInt();
			  System.out.println("Enter floor (1-5): ");
			  int room = sc.nextInt();
			  
			  
			  
			if (hotel[7-floor][room-1] == 0) {
				hotel[7-floor][room-1] = 1;
			  System.out.println("Check-in successful!");		
			  }
			
			else {
				System.out.println("Room already occupied!");
			}
			
		  }
		  
		  else if(choice==3) {
			  
			  System.out.println("Enter floor (1-7): ");
			  int floor = sc.nextInt();
			  System.out.println("Enter floor (1-5): ");
			  int room = sc.nextInt();
			  
			  if (hotel[7-floor][room-1] == 1) {
					hotel[7-floor][room-1] = 0;
				 	System.out.println("Check-out successful!");
				  }
				
				else {
					System.out.println("Room already empty!");
				}
				
			  }
		  
		  else if(choice ==4) {
			  x = false;
		  }
		  }
			  
		  }
			  
			  
			  
		  }
	


