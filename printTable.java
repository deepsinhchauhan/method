public class printTable {
    public static String printTable(int n){
        for (int i = 1; i <= 10; i++) {
            System.out.println(n+"x"+i+"="+n*i);
        }
        return "";
    }
    public static void main(String[] args) {
        printTable(5);
    }
}
