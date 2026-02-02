

public class Student {
    public static void main(String[] args) {
        Stu s1 = new Stu(12,"Abhishek");
        Stu s2 = new Stu(13,"Siddarth");
        Stu s3 = new Stu();
    }
}


class Stu{
    int id;
    String name;

    public Stu() {
        id = 12;
        name="Abhishek";
        System.out.println("id = "+id+" Name = "+name);
    }

    

    public Stu(int id ,String name) {
        id = id;
        name= name;
        System.out.println("id = "+id+" Name = "+name);
    }
    
}