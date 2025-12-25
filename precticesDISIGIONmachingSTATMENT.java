import java.util.Scanner;
public class precticesDISIGIONmachingSTATMENT {
    public static void main(String[] args) {
            // byte m1,m2,m3;
            // Scanner sc = new Scanner(System.in);
            // System.out.println("enter yout marks in physics");
            // m1 = sc.nextByte();
            // System.out.println("enter yout marks in chemistory");
            // m2 = sc.nextByte();

            // System.out.println("enter yout marks in mathematics");
            // m3 = sc.nextByte();

            // float avg = (m1+m2+m3)/3.0f;
            // System.out.println("Your overall percentage : "+avg);
            // if(avg >= 40 && m1>=33 && m2>=33 && m3>=33){
            //     System.out.println("congralutaions, you have been promoted");
            // }
            // else{
            //     System.out.println("sorry , you have been not promoted : plece try again you read to slow");

            // }



            // Scanner sc = new Scanner(System.in);
            // System.out.print("enter yout income : ");
        
            // float tax = 0;
            // float income = sc.nextFloat();
            // if(tax<=2.5){
            //     tax = tax +0;
            // }
            // else if(tax>2.5f && tax <= 5f){
            //     tax = tax + 0.05f * (income-2.5f);
            // }
            // else if(income>5f && income <=10f){
            //     tax = tax + 0.05f * (5.0f-2.5f);
            //     tax = tax + 0.05f *(income - 5f);
            // }
            // else if(income>10f ){
            //     tax = tax + 0.05f * (5.0f-2.5f);
            //     tax = tax + 0.02f *(10.0f - 5f);
            //     tax = tax + 0.03f *(income - 10.0f);
            // }
            // System.out.println("the total tax paid by the empoloyee is : " + tax);





            Scanner sc = new Scanner(System.in);
            System.out.print("enter your day number : ");
            int day = sc.nextInt();
            switch (day) {
                case 1 ->System.out.println("monday");
                case 2 ->System.out.println("tuesday");

                case 3 ->System.out.println("wednesday");

                case 4 ->System.out.println("thuresday");

                case 5 ->System.out.println("friday");

                case 6 ->System.out.println("saturday");

                case 7 ->System.out.println("sunday");

            }
    }
    
}
