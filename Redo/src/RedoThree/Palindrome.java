package RedoThree;

public class Palindrome {
    public static void main(String[] args) {
        int n = 101;
      boolean ans =  palin(n);
        System.out.println(ans);
    }
    static boolean palin(int n){
        int ans = 0;
        int ori = n;
        while(n > 0){
            int rem = n % 10;
            ans = (ans * 10) + rem;
            n = n / 10;
        }
        return ans == ori;
    }
}
