package RedoThree;

public class SumOfNum {
    public static void main(String[] args) {
        int n = 2468;
       int ans = sum(n);
        System.out.println(ans);
    }
    //int sum = 0;
    static int sum(int n){
        int sum = 0;
        while(n > 0){
            int ans = 0;
            int rem = n % 10;
            ans = 10 * ans + rem;
            sum = sum + ans;
            n = n / 10;
        }
        return sum;
    }
}
