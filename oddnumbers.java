public class oddnumbers {
    public static void printOddNumbers(int start, int end){
        for(int i=start;i<=end;i++){
            if(i%2!=0){
                System.out.print(i+" ");
            }
        }
    
    }
    public static void main(String[] args) {
        printOddNumbers(1, 9);
    }
}
