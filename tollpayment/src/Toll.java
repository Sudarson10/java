import java.util.*;
public class Toll {
    private int vehicleNumber;
    private String vehicleType;
    private boolean isVip;
    private double amount;
    public Toll(int vehicleNumber,String vehicleType,char vip,double amount){
        this.vehicleNumber=vehicleNumber;
        this.vehicleType=vehicleType;
        this.isVip=(vip=='Y'|| vip=='y');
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
    public double getAmount(){
        return this.amount;
    }
}
