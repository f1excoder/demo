class emp1 {
    String name="arjun";
    int age=21;
    String job="sde";

    void display(){

        System.out.println("name ="+name +"age="+age +"job= "+job);
    }
}

class main11{
    public static void main(String[] args) {
        emp1 em = new emp1();
        em.display();
    }
}
