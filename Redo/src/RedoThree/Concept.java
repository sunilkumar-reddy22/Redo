package RedoThree;

public class Concept {
    public static void main(String[] args) {
        int n = 5;
        concept(n);
    }
    static void concept(int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        concept(--n); //n-- vs --n.
    }
}
