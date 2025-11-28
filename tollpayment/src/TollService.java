import java.util.*;
public class TollService {
    private TollService(){}
    public static TollService instance;
    private ArrayList<Toll> toll1=new ArrayList<>();
    private ArrayList<Toll> toll2=new ArrayList<>();
    private ArrayList<Toll> toll3=new ArrayList<>();
    private HashMap<Integer,ArrayList<Toll>> vehicleWithNo=new HashMap<>();
    private HashMap<Integer,Vehicle> vehicleObjects=new HashMap<>();
    private int[][] cost={
            {20,50,70},
            {50,90,110},
            {100,150,175}
    };

    public static TollService getInstance(){
        if(instance==null){
            instance=new TollService();
        }
        return instance;
    }
    public void putTollDetails(int vehicleNumber,String vehicleType,char vip,int start,int dest){
        vehicleWithNo.put(vehicleNumber,new ArrayList<>());
        for(int i=start;i<=dest;i++){
            double amount=0;
            amount+=getCost(i,vehicleType);
            if(vip=='Y' || vip=='y'){
                double discount=(20.00/100.00)*amount;
                amount-=discount;
            }
            Toll toll=new Toll(vehicleNumber,vehicleType,vip,amount);
            if(i==0){
                toll1.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
            else if(i==1){
                toll2.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
            else{
                toll3.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
        }
    }
    public double getCost(int i,String vehicleType){
        if(vehicleType.equalsIgnoreCase("car")){
            return cost[0][i];
        }
        else if(vehicleType.equalsIgnoreCase("bus")){
            return cost[1][i];
        }
        else{
            return cost[2][i];
        }
    }
    public void putVehicleDetails(int vehicleNumber,String vehicleType,char vip,int start,int dest){
        double amount=getTotalAmount(vehicleNumber);
        Vehicle vehicle=new Vehicle(vehicleNumber,vehicleType,vip,start,dest,amount);
        vehicleObjects.put(vehicleNumber,vehicle);
    }
    public double getTotalAmount(int vehicleNumber){
        double amount=0;
        ArrayList<Toll> toll=vehicleWithNo.get(vehicleNumber);
        for(Toll obj:toll){
            amount+=obj.getAmount();
        }
        return amount;
    }
    public void getVehicleWithNumber(int vehicleNumber){
        if(!vehicleObjects.containsKey(vehicleNumber)){
            System.out.println("Wrong Vehicle NUmber");
        }
        else{
            Vehicle vehicle=vehicleObjects.get(vehicleNumber);
            printVehicleDetails(vehicle);
            System.out.println();
            System.out.println();
            ArrayList<Toll> toll=vehicleWithNo.get(vehicleNumber);
            for(Toll t:toll){
                if(toll1.contains(t)){
                    System.out.println("Toll-1:");
                    printTollDetails(t);
                    System.out.println();
                }
                else if(toll2.contains(t)){
                    System.out.println("Toll-2:");
                    printTollDetails(t);
                    System.out.println();
                }
                else{
                    System.out.println("Toll-3:");
                    printTollDetails(t);
                    System.out.println();
                }
            }
        }

    }
    public void printVehicleDetails(Vehicle vehicle){
        System.out.println("Vehicle Number: "+vehicle.getVehicleNumber());
        System.out.println("Vehicle Type: "+vehicle.getVehicleType());
        System.out.println("VIP: "+vehicle.getIsVip());
        System.out.println("Start: "+vehicle.getStart());
        System.out.println("Destination: "+vehicle.getDest());
        System.out.println("Total Amount: : "+vehicle.getAmount());
    }
    public void printTollDetails(Toll toll){
        System.out.println("Vehicle Number: "+toll.getVehicleNumber());
        System.out.println("Vehicle Type: "+toll.getVehicleType());
        System.out.println("VIP: "+toll.getIsVip());
        System.out.println("Amount: : "+toll.getAmount());
    }
    public void getTollDetailsWithNumber(int tollNumber){
        if(!(tollNumber>=1 && tollNumber<=3)){
            System.out.println("Wrong Toll NUmber");
        }
        else{
            if(tollNumber==1){
                for(Toll toll:toll1){
                    System.out.println("Toll-1 Details:");
                    printTollDetails(toll);
                }
                if(toll1.size()==0){
                    System.out.println("No vehicles visited Yet");
                }
            }
            else if(tollNumber==2){
                for(Toll toll:toll2){
                    System.out.println("Toll-2 Details:");
                    printTollDetails(toll);
                }
                if(toll2.size()==0){
                    System.out.println("No vehicles visited Yet");
                }
            }
            else{
                for(Toll toll:toll3){
                    System.out.println("Toll-3 Details:");
                    printTollDetails(toll);
                }
                if(toll3.size()==0){
                    System.out.println("No vehicles visited Yet");
                }
            }
        }

    }
    public void getVehicleDetails(int vehicleNumber){
        if(!vehicleObjects.containsKey(vehicleNumber)){
            System.out.println("Wrong Vehicle NUmber");
        }
        else{
            Vehicle vehicle=vehicleObjects.get(vehicleNumber);
            printVehicleDetails(vehicle);
            System.out.println();

        }
    }
    public boolean validType(String vehicleType){
        return (vehicleType.equalsIgnoreCase("car")||vehicleType.equalsIgnoreCase("bus")||vehicleType.equalsIgnoreCase("truck"));
    }
    public boolean validVip(char vip){
        return (vip=='Y'||vip=='y'||vip=='N'||vip=='n');
    }
    public boolean validPoint(int point){
        return (point==0||point==1||point==2);
    }
    public void putShortestTollDetails(int vehicleNumber,String vehicleType,char vip,int start,int dest){
        vehicleWithNo.put(vehicleNumber,new ArrayList<>());
        HashSet<Integer> shortestPath=new HashSet<>();
        shortestPath.add(start);
        shortestPath.add(dest);
        for(int i:shortestPath){
            double amount=0;
            amount+=getCost(i,vehicleType);
            if(vip=='Y' || vip=='y'){
                double discount=(20.00/100.00)*amount;
                amount-=discount;
            }
            Toll toll=new Toll(vehicleNumber,vehicleType,vip,amount);
            if(i==0){
                toll1.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
            else if(i==1){
                toll2.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
            else{
                toll3.add(toll);
                if(vehicleWithNo.containsKey(vehicleNumber)){
                    ArrayList<Toll> array=vehicleWithNo.get(vehicleNumber);
                    array.add(toll);
                    vehicleWithNo.put(vehicleNumber,array);
                }
            }
        }

    }
}

