import java.util.*;
class regs {
    String username;
    String email;
    long phone;
    String password;

    //constructor
    regs(String username,String email,long phone,String password)
        {
            this.username=username;
            this.email=email;
            this.phone=phone;
            this.password=password;

         }

    void display()
         {
        System.out.println("username :  "+username+ "  emailid   :"+email+"  phone no   "+phone+"  password : "+password);
         }
}

class mainreg{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
       // System.out.println("main method");
        System.out.println("enter username name :");
        String username=sc.next();
        System.out.println("enter phonenumber:");
        long phone=sc.nextLong();
        System.out.println("enter mail id :");
        String email=sc.next();
        System.out.println("enter password :");
        String password=sc.next();

        regs r1=new regs(username, email, phone,password);
        r1.display();
    }

}

