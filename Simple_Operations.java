import java.util.Scanner;
class Product{
    public static void main(String[] args){
        Scanner xy= new Scanner(System.in);
        System.out.println("Enter your first value : ");
        double Num1=xy.nextDouble();
        System.out.println("Enter your second value :");
        double Num2=xy.nextDouble();
        System.out.println("The product is "+Num1*Num2);
        System.out.println("The sum is "+(Num1+Num2));
        System.out.println("The difference is "+(Num1-Num2));
        System.out.println("The quotient is "+(Num1/Num2));
        System.out.println("The modulus is "+(Num1%Num2));
        


        xy.close();

 }
}
