import java.util.*;

public class Mail {
    private int id;
    private static int counter;
    private String sender;
    private String receiver;
    private String subject;
    private String content;
    private HashSet<String> tag=new HashSet<>();
    private boolean spam;
    public Mail(String sender,String receiver,String subject,String content){
        this.id=++counter;
        this.sender=sender;
        this.receiver=receiver;
        this.subject=subject;
        this.content=content;
    }
    public int getId(){
        return this.id;
    }
    public String getReceiver(){
        return this.receiver;
    }
    public String getSender(){
        return this.sender;
    }
    public String getSubject(){
        return this.subject;
    }
    public String getContent(){
        return this.content;
    }
    public HashSet<String> getTag(){
        return this.tag;
    }
    public boolean getSpam(){
        return this.spam;
    }
    public void setTags(HashSet<String> tags){
        this.tag=tags;
    }
    public void setSpam(){
        this.spam=true;
    }
}
