interface payment
{
    void pay(double amount);
}
class paywithcards implements payment{

    @Override
    public void pay(double amount)
    {
        System.out.println("Paid ₹" + amount + " using Credit Card");
    }
    
}
class paywithcash implements payment{

    @Override
    public void pay(double amount)
    {
        System.out.println("Paid ₹" + amount + " using CASH");
    }
    
}
class paywithupi implements payment{

    @Override
    public void pay(double amount)
    {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
    
}
public class AssB2 {

    public static void main(String[] args) {
        paywithcards pc = new paywithcards();
        paywithcash pca = new paywithcash();
        paywithupi pu = new paywithupi();

        pc.pay(1200);
        pca.pay(3000);
        pu.pay(4000);
    }
}