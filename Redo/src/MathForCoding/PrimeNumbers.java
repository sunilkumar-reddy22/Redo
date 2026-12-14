package MathForCoding;

public class PrimeNumbers {
    public static void main(String[] args) {
        int n = 17;
       boolean ans =  Find(n);
        System.out.println(ans);
    }
    static boolean Find(int n){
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
