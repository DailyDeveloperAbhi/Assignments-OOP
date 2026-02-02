public class Calculator {
    public static void main(String[] args) {
        Addition a1 = new Addition(1, 2);
        Addition a2 = new Addition(1, 2,3);
        Addition a3 = new Addition(1, 2,4,3);
    }
}
class Addition{
    
    Addition(int a,int b)
    {
        System.out.println(" Addition of two numbers = "+ (a+b));
    }
     Addition(int a,int b,int c)
    {
        System.out.println(" Addition of three numbers = "+ (a+b+c));
    }
     Addition(int a,int b, int c , int d)
    {
        System.out.println(" Addition of four numbers = "+ (a+b+c+d));
    }

}
