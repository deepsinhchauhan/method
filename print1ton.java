import java.util.Scanner;

public class print1ton {
    public static void printNumbers1ToN(int n){
        for(int i=1;i<=n;i++){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the last number:");
        int a=sc.nextInt();
        printNumbers1ToN(a);
    }
}