public class Tip01 {
    public static void main(String[] args) {
        //Find everyone's indivudlal total after tax(5%) and tip(15%)
        /*
        int person1= 10;
        int person2= 12;
        int person3= 9;
        int person4= 8;
        int person5= 7;
        int person6= 15;
        int person7= 11;
        int person8= 30;
        */

        double[] owes = {10, 12,9,8,7,15,11,30};

        for (int i = 0; i < 8; i++) {

            double total =  owes[i] = owes[i]+(owes[i] * 0.05)+(owes[i]*0.15);
            System.out.println(String.format("%.2f",total));
            System.out.println("*********************");


        }

        
        /*This is what everyone owes before tax and tip:
        Person 1: $10
        Person 2: $12
        Person 3: $9
        Person 4: $8
        Person 5: $7
        Person 6: $15
        Person 7: $11
        Person 8: $30
        */
        
    }    
}
