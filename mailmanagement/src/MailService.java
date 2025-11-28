import java.util.*;
public class MailService {
    private MailService(){}
    private static MailService instance;
    ArrayList<Mail> mailObj=new ArrayList<>();
    ArrayList<Mail> spamObj=new ArrayList<>();
    HashSet<String> tags=new HashSet<>();
    HashMap<String,HashSet<Mail>> user=new HashMap<>();
    HashMap<Integer,Mail> mailId=new HashMap<>();

    public static MailService getInstance(){
        if(instance==null){
            instance=new MailService();
        }
        return instance;
    }

    public void putMail(String sender,String receiver,String subject,String content){
        Mail mail=new Mail(sender,receiver,subject,content);
        mailObj.add(mail);
        mailId.put(mail.getId(),mail);
        System.out.println("Id for this mail:"+mail.getId());
        mapUserMail(mail.getId(),sender,receiver);
    }
    public void tagAMail(int id,String tag){
        if(!mailId.containsKey(id)){
            System.out.println("Id Invalid");
        }
        else if(tags.size()==0){
            System.out.print(0);
            System.out.println();
        }
        else{
            System.out.println();
            HashSet<String> tagMail=new HashSet<>();
            String[] words=tag.split(" ");
            for(String word:words){
                tagMail.add(word);
                tags.add(word);
            }
            Mail obj=mailId.get(id);
            obj.setTags(tagMail);

        }

    }
    public void spamAMail(int id){
        if(!mailId.containsKey(id)){
            System.out.println("Id Invalid");
        }
        else if(spamObj.size()==0){
            System.out.print(0);
            System.out.println();
        }
        else{
            System.out.println();
            Mail obj=mailId.get(id);
            obj.setSpam();
            spamObj.add(obj);
        }
    }
    public void getMail(int id){
        if(!mailId.containsKey(id)){
            System.out.println("Id Invalid");
        }
        else{
            Mail obj=mailId.get(id);
            describeMail(obj);
        }
    }
    public void deleteMail(int id){
        if(mailId.containsKey(id)){
            Mail obj=mailId.get(id);
            mailObj.remove(obj);
            spamObj.remove(obj);
            deleteTags(obj.getTag());
            deleteUserMail(obj.getSender(),obj.getReceiver(),id);
            mailId.remove(id);
            System.out.println("Mail Deleted");
        }
    }
    public void showStats(){
        System.out.println("Total Number of Mails:"+mailObj.size());
        System.out.println("Total Number of Tags:"+tags.size());
        System.out.println("Total Number of Spams:"+spamObj.size());
    }
    public void recentMails(int number){
        if(number<0 || number>mailObj.size()){
            System.out.println("Invalid Number");
        }
        else{
            for(int i=mailObj.size()-1;i>=mailObj.size()-number;i--){
                Mail obj=mailObj.get(i);
                describeMail(obj);
            }
        }
    }
    public void describeMail(Mail obj){
        System.out.println("Id:"+obj.getId());
        System.out.println("Sender:"+obj.getSender());
        System.out.println("Receiver:"+obj.getReceiver());
        System.out.println("Subject:"+obj.getSubject());
        System.out.println("Content:"+obj.getContent());
        System.out.println("Tags:"+obj.getTag());
        System.out.println("Spam:"+obj.getSpam());
    }
    public void showTagMails(){
        for(String tag:tags){
            System.out.println(tag);
        }
    }
    public void showSpamMails(){
        for(Mail obj:spamObj){
            describeMail(obj);
        }
    }
    public void mapUserMail(int id,String sender,String receiver){
        String senderName=getName(sender);
        String receiverName=getName(receiver);
        markMail(senderName,id);
        markMail(receiverName,id);
    }
    public String getName(String email){
        String name="";
        for(char c:email.toCharArray()){
            if(c=='@'){
                break;
            }
            name+=c;
        }
        return name;
    }
    public void markMail(String name,int id){
        if(user.containsKey(name) && user.get(name).size()>0){
            HashSet<Mail> mails=user.get(name);
            mails.add(mailId.get(id));
            user.put(name,mails);
        }
        else{
            HashSet<Mail> mails=new HashSet<>();
            mails.add(mailId.get(id));
            user.put(name,mails);
        }
    }
    public void getMailWithUser(String name){
        if(!user.containsKey(name)){
            System.out.println("UserName not found");
        }
        else{
            HashSet<Mail> mails=user.get(name);
            for(Mail mail:mails){
                describeMail(mail);
            }
        }
    }
    public void deleteUserMail(String sender,String receiver,int id){
        String senderName=getName(sender);
        String receiverName=getName(receiver);
        deleteMailByUser(senderName,id);
        deleteMailByUser(receiverName,id);
    }
    public void deleteMailByUser(String name,int id){
        HashSet<Mail> mails=user.get(name);
        Mail obj=mailId.get(id);
        mails.remove(obj);

    }
    public void deleteTags(HashSet<String> tag){
        for(String s:tag){
            tags.remove(s);
        }
    }

}
