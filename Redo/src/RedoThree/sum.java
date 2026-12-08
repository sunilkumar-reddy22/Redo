package RedoThree;

public class sum {
    public static void main(String[] args) {
        int n = 5;
      int ans =  Add(n);
      int res = Mul(n);
        System.out.println(res);
        System.out.println(ans);
    }
    static int Add(int n){
        if(n < 1){
            return 0;
        }
        return n + Add(n - 1);
    }
    static int Mul(int n){
        if(n == 1){
            return 1;
        }
        return n * Mul(n -1);
    }
}
