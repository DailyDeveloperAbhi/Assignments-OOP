abstract class shape
{
    abstract void draw();
} 
class circle extends  shape
{

    @Override
    void draw() {
        System.out.println("Drawing a circle....");
    }
    
}
public class AssB3 {
    public static void main(String[] args) {
        circle c =new circle();
        c.draw();
    }
}

