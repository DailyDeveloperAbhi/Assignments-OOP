import java.util.*;
public class Ass2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter product id : ");
        int id = sc.nextInt();

        System.out.println(" Enter product Name : ");
        String name = sc.next();

        System.out.println(" Enter product Price : ");
        int price = sc.nextInt();

        System.out.println(" Enter product Quantity : ");
        int qt = sc.nextInt();

        product p1 = new product();
        product p2 = new product(id,name,price,qt);
        p2.Display();

    }
   
    
}
class product {
    int id ;
    String Name;
    int price;
    int qt;

    product() {
        id = 12;
        Name = "Adidas 123";
        price = 1232;
        qt = 12;
    }
    product(int id,String name , int p , int q) {
        id = id;
        Name = name;
        price = p;
        qt = q;
    }
    public void Display()
    {
        System.out.println("id = "+ id +" Name = "+Name+" Price = "+price+" Quantity = "+ qt);
        System.out.println("Total Price - "+price*qt);
    }
    
    
}
