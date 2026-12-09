package RecursionPractice;

public class CountZeros {
    public static void main(String[] args) {
        int n = 23040;
       int ans = find(n);
        System.out.println(ans);
    }
    static int find(int n){
        return helper(n,0);
    }
    static int helper(int n , int c){
        if(n == 0){
            return c;
        }
        int rem = n % 10;
        if(rem == 0){
            return helper(n/10,c+1);
        }
        return helper(n/10,c);
    }
}
