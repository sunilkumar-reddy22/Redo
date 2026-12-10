package MathForCoding;

public class Primenum {
    public static void main(String[] args) {
        int n = 18;
        for(int i = 1; i <= n; i++){
            boolean ans = find(i);
            System.out.println(i + " " + ans);
        }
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
