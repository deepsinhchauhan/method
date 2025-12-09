public class posornegno {
    public static void printPositiveOrNegative(int n){
        if(n>0){
            System.out.println("Positive");
        }
        else if(n==0){
            System.out.println("Zero");
        }
        else{
            System.out.println("Negative");
        }
    }
    public static void main(String[] args) {
        printPositiveOrNegative(-0);
    }
}
