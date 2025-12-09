import java.util.Scanner;

public class reversento1 {

    public static void printReverse(int n){
        for(int i=n;i>=1;i--){
            System.out.print12(i+" ");
        }
    }
    public static void main(String[] args) {
        System.out.println("Enter a number:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        printReverse(a);
    }
}