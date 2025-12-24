class chat {
    String sender;
    String receiver;
    String platform;


    void setSender(String arg){
        sender=arg;
    }    
     void setReceiver(String arg){
        receiver=arg;
    }   
     void setPlatfrom(String arg){
        platform=arg;
     }

    String getSender(){
        return sender;
    }
    String getReceiver(){
        return receiver;
    }
    String getplatfrom(){
        return platform;
    }
}
