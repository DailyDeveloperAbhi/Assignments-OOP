
class superclass 
{
    public void reverse()
    {
        String str = "madam";
        String rev="";
        char ch;

        for(int i = 0;i<str.length();i++)
        {
            ch = str.charAt(i);
            rev = ch + rev;
        }
    }
}
class subclass extends superclass
{
    public void palindrome()
    {
        System.out.println("this is frist function from sub class");
    }
}
public class AssB1 {
    public static void main(String[] args) {
        
        subclass sc  = new subclass();
        
    }
}