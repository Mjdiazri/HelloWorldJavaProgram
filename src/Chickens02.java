public class Chickens02 {
    public static void main(String[] args) {
        //Put yout code here
        int lunesEggs = 100;
        int martesEggs = 121;
        int miercolesEggss = 117;
        double precio = 0.18;
        int x=1;

        double dailyAverage = (lunesEggs + martesEggs + miercolesEggss)/3.0;
        double monthlyAverage = (lunesEggs + martesEggs + miercolesEggss) /30.0;
        double monthlyProfit = monthlyAverage * precio;
        x++;



        System.out.println("Daily Average:   " +dailyAverage);
        System.out.println("Monthly Average: " +monthlyAverage);
        System.out.println("Monthly Profit:  $" +monthlyProfit);
        System.out.println(x);
    }
    
}
