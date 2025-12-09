public class grade {
    public static void printGrade(int marks){
        if(marks>=40){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }
    }
    public static void main(String[] args) {
        printGrade(39);
    }
}