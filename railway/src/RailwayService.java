import java.util.*;
public class RailwayService {
    private RailwayService() {
    }

    public static RailwayService instance;
    ArrayList<Passenger> booked = new ArrayList<>();
    Queue<Integer> lower = new LinkedList<>();
    Queue<Integer> middle = new LinkedList<>();
    Queue<Integer> upper = new LinkedList<>();
    Queue<Integer> waiting = new LinkedList<>();
    Queue<Integer> rac = new LinkedList<>();
    ArrayList<Passenger> waitingList = new ArrayList<>();

    public void showBooked() {
        for (Passenger p : booked) {
            System.out.println(p);
        }
    }

    public static RailwayService getInstance() {
        if (instance == null) {
            instance = new RailwayService();
            for (int i = 1; i <= 3; i++) {
                instance.lower.add(i);
                instance.middle.add(i + 10);
                instance.upper.add(i + 20);
                instance.rac.add(i + 30);
                instance.waiting.add(i + 40);
            }
        }
        return instance;
    }

    public void bookTicket(String name, int age, char gender) {
        if (important(age, gender)) {
            if (lower.size() > 0) {
                bookLower(name, age, gender);
            } else if (middle.size() > 0) {
                bookMiddle(name, age, gender);
            } else if (upper.size() > 0) {
                bookUpper(name, age, gender);
            } else if (rac.size() > 0) {
                bookRac(name, age, gender);
            } else if (waiting.size() > 0) {
                bookWaiting(name, age, gender);
            } else {
                System.out.println("All seats were already booked!!!");
            }
        } else {
            bookNonImportantTicket(name, age, gender);
        }

    }

    public boolean important(int age, char gender) {
        return age > 60 || gender == 'f' || gender == 'F';
    }

    public void bookLower(String name, int age, char gender) {
        Passenger obj = new Passenger(lower.poll(), name, age, gender, "lower");
        System.out.println(obj);
        booked.add(obj);
    }

    public void bookMiddle(String name, int age, char gender) {
        Passenger obj = new Passenger(middle.poll(), name, age, gender, "middle");
        System.out.println(obj);
        booked.add(obj);
    }

    public void bookUpper(String name, int age, char gender) {
        Passenger obj = new Passenger(upper.poll(), name, age, gender, "upper");
        System.out.println(obj);
        booked.add(obj);
    }

    public void bookRac(String name, int age, char gender) {
        Passenger obj = new Passenger(rac.poll(), name, age, gender, "rac");
        System.out.println(obj);
        booked.add(obj);
    }

    public void bookWaiting(String name, int age, char gender) {
        Passenger obj = new Passenger(waiting.poll(), name, age, gender, "waiting");
        System.out.println(obj);
        waitingList.add(obj);
    }

    public void bookNonImportantTicket(String name, int age, char gender) {
        if (middle.size() > 0) {
            bookMiddle(name, age, gender);
        } else if (upper.size() > 0) {
            bookUpper(name, age, gender);
        } else if (lower.size() > 0) {
            bookLower(name, age, gender);
        } else if (rac.size() > 0) {
            bookRac(name, age, gender);
        } else if (waiting.size() > 0) {
            bookWaiting(name, age, gender);
        } else {
            System.out.println("All seats were already booked!!!");
        }
    }

    public void cancel(int ticketId) {
        Passenger obj = getObject(ticketId);
        if (obj.getStatus().equals("lower") || obj.getStatus().equals("middle") || obj.getStatus().equals("upper")) {
            if (rac.size() != 3) {
                Passenger racObj = getRacObject();
                String status = obj.getStatus();
                racObj.setStatus(status);
            }
            if (obj.getStatus().equals("lower")) {
                lower.add(obj.getTicketId());
                booked.remove(obj);
            }
            if (obj.getStatus().equals("middle")) {
                middle.add(obj.getTicketId());
                booked.remove(obj);
            }
            if (obj.getStatus().equals("upper")) {
                upper.add(obj.getTicketId());
                booked.remove(obj);
            }
        } else if (obj.getStatus().equals("rac")) {
            if (waiting.size() != 3) {
                Passenger waitingObj = getWaitingObject();
                String status = obj.getStatus();
                waitingObj.setStatus(status);
                rac.add(obj.getTicketId());
                waitingList.remove(waitingObj);
                booked.remove(obj);
                booked.add(waitingObj);
                waiting.add(waitingObj.getTicketId());
            }

        } else {
            waitingList.remove(obj);
        }

    }
    public Passenger getObject(int ticketId){
        for(Passenger p:booked){
            if(p.getTicketId()==ticketId){
                return p;
            }
        }
        return null;
    }
    public Passenger getRacObject(){
        for(Passenger p:booked){
            if(p.getStatus().equals("rac")){
                return p;
            }
        }
        return null;
    }
    public Passenger getWaitingObject(){
        for(Passenger p:waitingList){
                return p;
        }
        return null;
    }
    public void showAvailable(){
        System.out.println("Lower:"+lower.size());
        System.out.println("Middle:"+middle.size());
        System.out.println("Upper:"+upper.size());
        System.out.println("RAC:"+rac.size());
        System.out.println("Waiting:"+waiting.size());
    }

    }



