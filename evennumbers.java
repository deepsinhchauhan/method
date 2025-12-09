public class evennumbers {
    public static void printEvenNumbers(int start, int end){
        for(int i=start;i<=end;i++){
            if(i%2==0){
                System.out.print(i+" ");
            }
        }
    
    }
    public static void main(String[] args) {
        printEvenNumbers(2, 10);
    }

}
