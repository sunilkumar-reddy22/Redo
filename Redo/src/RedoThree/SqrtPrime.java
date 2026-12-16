package RedoThree;

public class SqrtPrime {
    public static void main(String[] args) {
        int n = 18;
        //using for loop to print start to n.
        for(int i = 0; i <= n; i++){
           boolean ans = Sqrt(i);
            System.out.println(i + " " + ans);
        }

    }
    static boolean Sqrt(int n){
        int c = 2;
        if(n <= 1){
            return false;
        }
        //we are using square root method,Sqrt on both sides.
        while(c * c <= n){
            if(n % c == 0){
                return false;
            }
            c++;
        }
        return true;
    }
}
