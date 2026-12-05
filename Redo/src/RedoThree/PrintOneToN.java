package RedoThree;

public class PrintOneToN {
    public static void main(String[] args) {
        int n = 5;
        num(n);
    }
    static void num(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        num(n -1);
        System.out.println(n);
       // num(n -1);
    }
}
