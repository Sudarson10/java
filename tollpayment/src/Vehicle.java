import java.util.*;
public class Vehicle {
    private int vehicleNumber;
    private String vehicleType;
    private boolean isVip;
    private double amount;
    private int start;
    private int dest;
    public Vehicle(int vehicleNumber,String vehicleType,char vip,int start,int dest,double amount){
        this.vehicleNumber=vehicleNumber;
        this.vehicleType=vehicleType;
        this.isVip=(vip=='Y'|| vip=='y');
        this.start=start;
        this.dest=dest;
        this.amount=amount;
    }
    public int getVehicleNumber(){
        return this.vehicleNumber;
    }

    public String getVehicleType(){
        return this.vehicleType;
    }

    public boolean getIsVip(){
        return this.isVip;
    }

    public int getStart(){
        return this.start;
    }

    public int getDest(){
        return this.dest;
    }

    public double getAmount(){
        return this.amount;
    }
}
