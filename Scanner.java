import java.util.Scanner;
class Inputs{
    public static void main(String[] args){
        Scanner Jk= new Scanner(System.in);
        System.out.println("Enter your name : ");
        String Name=Jk.nextLine();
        System.out.println("How old are you "+Name+"?");
        String age=Jk.nextLine();
        System.out.println(age+" Looks good on you!");
        System.out.println("Whats your hobby : ");
        String hobby=Jk.nextLine();
        System.out.println(hobby+" is an amazing hobby! ");
Jk.close();


    }
}

