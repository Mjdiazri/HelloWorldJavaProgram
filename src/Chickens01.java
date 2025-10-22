public class Chickens01 {
    public static void main(String[] args) {
        //Put yout code here
        int eggsPerChicken = 4;
        int chickenCount = 8;

        int huevosLunes = eggsPerChicken * chickenCount; //15-32
        chickenCount += 1;
        int huevosMartes = eggsPerChicken * chickenCount; //20 -36
        chickenCount -= (chickenCount/2);
        int huevosMiercoles = eggsPerChicken * chickenCount; //10-16

        int totalEggs = huevosLunes + huevosMartes + huevosMiercoles;
        System.out.println(totalEggs);

        //Deficiencia 1 java
        double x = 9/2;
        System.out.println(x);

        final double PI = 3.141592;
    }   
}
