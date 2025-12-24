class Phone {
    int ram;      
    float price;   
    int  storage;
}

class P1 {
    public static void main(String[] args) {
        Phone iphone = new Phone();
        iphone.ram = 16;
        iphone.price = 80000;
        iphone.storage=128;

        Phone samsung = new Phone();
        samsung.ram = 12;
        samsung.price = 75000;
        samsung.storage=256;

        Phone oppo = new Phone();
        oppo.ram = 10;
        oppo.price = 60000;
        oppo.storage=128;

        System.out.println(" iPhone ");
        System.out.println("RAM: " + iphone.ram + " GB");
        System.out.println("Price: =" + iphone.price);

        System.out.println("Samsung ");
        System.out.println("RAM: " + samsung.ram + " GB");
        System.out.println("Price: =" + samsung.price);

        System.out.println("Oppo");
        System.out.println("RAM: " + oppo.ram + " GB");
        System.out.println("Price: =" + oppo.price);
    }
}
