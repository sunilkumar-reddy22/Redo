package RedoThree;

public class Factorial {
    public static void main(String[] args) {
        int n = 5;
        int ans = rev(n);
        System.out.println(ans);
    }
    static int rev(int n){
        if(n < 1){
            return 1;
        }
        return n * rev(n - 1);
    }
}
