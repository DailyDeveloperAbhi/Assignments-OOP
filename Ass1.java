import java.util.Scanner;
public class Ass1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Frist number");
        int a = sc.nextInt();
        System.out.println("Enter second number");
        int b = sc.nextInt();
        System.out.println("Enter operation ");
        char ch = sc.next().charAt(0);
        while (ch != 'x') {
            switch (ch) {
                case '+':
                    System.out.println("Addition = "+ (a+b));
                    break;
                case '-':
                    System.out.println("Subtraction = "+ (a-b) );
                    break;
                case '*':
                    System.out.println("Multipication = " +(a*b));
                    break;
                case '/':
                    System.out.println("Division = "+(a/b) );
                    break;
                case '^':
                    System.out.println("Power = "+Math.pow(a, b) );
                    break;
                case 'P':
                    if(isPrime(a)) {
                        System.out.println("it is a prime number");                        
                    }
                    else{
                        System.out.println("it is not prime");
                    }
                    break;
                case 'A':
                    {
                        System.out.println("Area = "+a*b);
                    }
                    break;
                case 'C':
                    {
                        System.out.println("No of arguments "+args.length);
                         if (args.length == 0) {
            System.out.println("No command line arguments provided.");
        } else {
            System.out.println("Arguments provided:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("Argument " + i + ": " + args[i]);
            }
        }
                    }
                    
                    break;
                default:
                    System.out.println("Invaild symbol");
            
            }
            System.out.println("Enter operation ");
            ch = sc.next().charAt(0);
        }
    }
    public static Boolean isPrime(int a)
    {
        for(int i = 2;i<a/2;i++)
        {
            if(a%i==0)
            {
                return false;
            }
        }
        return true;
    }
}