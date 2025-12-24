class chatroom{
    public static void main(String[] args) {
        chat cr1=new chat();
        cr1.setPlatfrom("facebook");
        cr1.setReceiver("arjun");
        cr1.setSender("sree");
        System.out.println("SENDER NAME:"+cr1.getSender());
        System.out.println("RECIVER NAME :"+cr1.getReceiver());
        System.out.println("PLATFROM"+cr1.getplatfrom());


    }
}