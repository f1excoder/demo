
import java.util.Scanner;

class student {
    int id;
    String name;
    double marks;
    
    student(int id,String name,double marks)
    {
        System.out.println("constructor is running ");
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    void display()
    {
        System.out.println("id : "+id+"  student name : "+name+" mark = "+marks);
    }
}
class main{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
       // System.out.println("main method");
        System.out.println("enter student name :");
        String name=sc.next();
        System.out.println("enter student id :");
        int id=sc.nextInt();
        System.out.println("enter student mark :");
        double marks=sc.nextDouble();

        student st1=new student(id, name, marks);
        st1.display();
    }

}

