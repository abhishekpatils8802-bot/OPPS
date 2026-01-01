import java.util.Scanner;

public class PositiveAndNegative {
    public static void main(String[] args)
    {
        Scanner Abhi=new Scanner(System.in);
        System.out.println("Enter Number");
        int num= Abhi.nextInt();
        if(num>0){
            System.out.println(num + " Number is positive ");
        }else if (num<0) {
            System.out.println(num + " Number is negative");
        }else {
            System.out.println("Number is zero");
        }

        }

}
