class demo1{
    int x=10;
    static int y=20;
    void test()
    {
        System.out.println("test()..");
        
    }
    static void disp()
    {
        System.out.println("disp()...");
    }
}

class demo2{
    public static void main(String []args)
    {
        demo1 d1=new demo1();
        demo1.y=100;
        
        System.out.println(d1.y);
        System.out.println(d1.x);
        demo1 d2=new demo1();
        d2.x=400;
        demo1.y=500;
        System.out.println(d2.x);
        System.out.println(demo1.y);
        demo1.disp();
        d1.test();
        demo1 d3=new demo1();
        System.out.println(d3.x);
        System.out.println(d3.y);

    }
}