import java.util.*;
public class Passenger {
    private int ticketId;
    private String name;
    private int age;
    private char gender;
    private String status;
    public Passenger(int ticketId,String name,int age,char gender,String category){
        this.ticketId=ticketId;
        this.name=name;
        this.age=age;
        this.gender=gender;
        this.status=category;
    }
    public int getTicketId(){
        return this.ticketId;
    }
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public char getGender(){
        return this.gender;
    }
    public String getStatus(){
        return this.status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    @Override
    public String toString(){
        return "Ticked Id:"+this.getTicketId()+"\n"+
        "Name:"+this.getName()+"\n"+
        "Age:"+this.getAge()+"\n"+
        "Gender:"+this.getGender()+"\n"+
        "Status:"+this.getStatus();
    }

}
