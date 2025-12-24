class mail {
    String sender;
    String receiver;
    String msg;
    String subject;

    void setSubject(String arg){
        subject=arg;
    }


    void setSender(String arg){
        sender=arg;
    }    
     void setReceiver(String arg){
        receiver=arg;
    }   
     void setPlatfrom(String arg){
        msg=arg;
     }
     String getSubject(){
        return subject;
     }
     
    String getSender(){
        return sender;
    }
    String getReceiver(){
        return receiver;
    }
    String getplatfrom(){
        return msg;
    }
}
