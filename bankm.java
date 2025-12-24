class bankm {
    String name="arjun";
    int accno=21454;
    float bal=6548;

    void display(){

        System.out.println("name ="+name +"acc no="+accno +"bal is "+bal);
    }
}

class bankmm{
    public static void main(String[] args) {
        bankm e1m = new bankm();
        e1m.display();
    }
}
