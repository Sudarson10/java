import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TollService tollservice=TollService.getInstance();
        boolean loop=true;
        Scanner sc=new Scanner(System.in);
        while(loop){
            System.out.println("Enter \n1 Process Journey\n2 Toll Details\n3 Vehicle Details\n4 Shortest Path\n5 Exit");
            int choice=sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Enter Vehicle Number:");
                    int vehicleNumber=sc.nextInt();
                    System.out.println("Vehicle Type:(car/bus/truck)");
                    String vehicleType=sc.next();
                    while(!(tollservice.validType(vehicleType))){
                    System.out.println("Vehicle Type:(car/bus/truck)");
                    vehicleType=sc.next();
                    }
                    System.out.println("Enter Y/N for VIP:");
                    char vip=sc.next().charAt(0);
                    while(!(tollservice.validVip(vip))){
                        System.out.println("Enter Y/N for VIP:");
                        vip=sc.next().charAt(0);
                    }
                    System.out.println("Enter Starting Point:(0/1/2)");
                    int start=sc.nextInt();
                    while(!(tollservice.validPoint(start))){
                        System.out.println("Enter Starting Point:(0/1/2)");
                        start=sc.nextInt();
                    }
                    System.out.println("Enter Destination Point:(0/1/2)");
                    int dest=sc.nextInt();
                    while(!(tollservice.validPoint(dest))){
                        System.out.println("Enter Destination Point:(0/1/2)");
                        dest=sc.nextInt();
                    }
                    tollservice.putTollDetails(vehicleNumber,vehicleType,vip,start,dest);
                    tollservice.putVehicleDetails(vehicleNumber,vehicleType,vip,start,dest);
                    tollservice.getVehicleWithNumber(vehicleNumber);
                    break;
                case 2:
                    System.out.println("Enter Toll Number:(1/2/3)");
                    int tollNumber=sc.nextInt();
                    tollservice.getTollDetailsWithNumber(tollNumber);
                    break;
                case 3:
                    System.out.println("Enter Vehicle Number:");
                    int vehicleNO=sc.nextInt();
                    tollservice.getVehicleDetails(vehicleNO);
                    break;
                case 4:
                    System.out.println("Enter Vehicle Number:");
                    vehicleNumber=sc.nextInt();
                    System.out.println("Vehicle Type:(car/bus/truck)");
                    vehicleType=sc.next();
                    while(!(tollservice.validType(vehicleType))){
                        System.out.println("Vehicle Type:(car/bus/truck)");
                        vehicleType=sc.next();
                    }
                    System.out.println("Enter Y/N for VIP:");
                    vip=sc.next().charAt(0);
                    while(!(tollservice.validVip(vip))){
                        System.out.println("Enter Y/N for VIP:");
                        vip=sc.next().charAt(0);
                    }
                    System.out.println("Enter Starting Point:(0/1/2)");
                    start=sc.nextInt();
                    while(!(tollservice.validPoint(start))){
                        System.out.println("Enter Starting Point:(0/1/2)");
                        start=sc.nextInt();
                    }
                    System.out.println("Enter Destination Point:(0/1/2)");
                    dest=sc.nextInt();
                    while(!(tollservice.validPoint(dest))){
                        System.out.println("Enter Destination Point:(0/1/2)");
                        dest=sc.nextInt();
                    }
                    tollservice.putShortestTollDetails(vehicleNumber,vehicleType,vip,start,dest);
                    tollservice.putVehicleDetails(vehicleNumber,vehicleType,vip,start,dest);
                    tollservice.getVehicleWithNumber(vehicleNumber);
                    break;
                case 5:
                    loop=false;
                    break;
                default:
                    continue;
            }
        }
    }
}