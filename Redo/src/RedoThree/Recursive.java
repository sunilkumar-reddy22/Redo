package RedoThree;

public class Recursive {
    public static void main(String[] args) {
        int n = 5;
        rev(n);
    }
    static void rev(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
        rev(n -1);
        System.out.println(n);
    }
}
