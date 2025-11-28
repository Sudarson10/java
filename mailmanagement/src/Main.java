import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MailService mail=MailService.getInstance();
        Scanner sc=new Scanner(System.in);
        boolean loop=true;
        while(loop){
            System.out.println("Enter\n1 Send Mail\n2 Read Mail\n3 Add Tag\n4 Add Spam \n5 Delete Mail \n6 Show Stats \n7 Tag Mails\n8 Spam Mails \n9 Search \n10 Exit");
            System.out.println("Enter Your Choice:");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter Sender Mail ID");
                    String sender=sc.next();
                    while(!sender.endsWith("@gmail.com")){
                        System.out.println("Enter Sender");
                        sender=sc.next();
                    }
                    System.out.println("Enter Reciever Mail ID");
                    String receiver=sc.next();
                    while(!receiver.endsWith("@gmail.com")){
                        System.out.println("Enter Receiver");
                        receiver=sc.next();
                    }
                    sc.nextLine();
                    System.out.println("Enter Subject");
                    String subject=sc.nextLine();
                    System.out.println("Enter Content");
                    String content=sc.nextLine();
                    mail.putMail(sender,receiver,subject,content);
                    break;
                case 2:
                    System.out.println("Enter ID");
                    int id= sc.nextInt();
                    mail.getMail(id);
                    break;
                case 3:
                    System.out.println("Enter ID");
                    int id1=sc.nextInt();
                    System.out.println("Enter Tags Seperated by White Spaces:");
                    sc.nextLine();
                    String tag=sc.nextLine();
                    mail.tagAMail(id1,tag);
                    break;
                case 4:
                    System.out.println("Enter ID");
                    int id2=sc.nextInt();
                    mail.spamAMail(id2);
                    break;
                case 5:
                    System.out.println("Enter ID");
                    mail.deleteMail(sc.nextInt());
                    break;
                case 6:
                    System.out.println("Stats:");
                    mail.showStats();
                    System.out.println("Enter Number of Recent Mails To View:");
                    mail.recentMails(sc.nextInt());
                    break;
                case 7:
                    System.out.print("Tagged Mails");
                    mail.showTagMails();
                    break;
                case 8:
                    System.out.print("Spam Mails");
                    mail.showSpamMails();
                    break;
                case 9:
                    System.out.println("Enter User Name:");
                    mail.getMailWithUser(sc.next());
                    break;
                case 10:
                    loop=false;
                    break;
                default:
                    ;
            }
        }
    }
}