package week6;

abstract class vijayshankar{
    abstract  void helicopterShot();
}
class Dhoni extends vijayshankar{

    @Override
    void helicopterShot() {
        System.out.println("i know helicopterShot");
    }
}
public class CricketExample {
    public static void main(String[] args) {
         vijayshankar obj=new Dhoni();
         obj.helicopterShot();
    }
}
