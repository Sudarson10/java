import java.util.*;
public class Main {
    public static void main(String[] args) {
        RailwayService r=RailwayService.getInstance();
        boolean loop=true;
        Scanner sc=new Scanner(System.in);
        while(loop){
            System.out.println("1. Book Ticket\n2. Cancel\n3. Show Booked Tickets\n4. Show Available Tickets\n5.Exit");
            int choice=sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter Name");
                    String name=sc.nextLine();
                    System.out.println("Enter Age:");
                    int age=sc.nextInt();
                    System.out.println("Enter Gender(M/F)");
                    char gender=sc.next().charAt(0);
                    r.bookTicket(name,age,gender);
                    break;
                case 2:
                    System.out.println("Enter Ticket Id");
                    r.cancel(sc.nextInt());
                    break;
                case 3:
                    r.showBooked();
                    break;
                case 4:
                    r.showAvailable();
                    break;
                case 5:
                    loop=false;
                    break;
            }
        }

    }
}