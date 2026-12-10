package MathForCoding;

public class Primenum {
    public static void main(String[] args) {
        int n = 23;
       boolean ans = find(n);
        System.out.println(ans);
    }
    static boolean find(int n){
        int c = 2;
        if(n <= 1){
            return false;
        }

        while(c * c <= n){
            if(n % c == 0){
                return false;
            }
            c++;
        }
        return true;
    }
}
