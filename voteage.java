import java.util.Scanner;

public class voteage {
    public static void checkVoteAge(int age){
        if(age>=18){
            System.out.println("You are eligible to vote");
        }
        else{
            System.out.println("You are not eligible to vote");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your age: ");
        int a =sc.nextInt();
        checkVoteAge(a);
    }
}
