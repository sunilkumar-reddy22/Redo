package RedoThree;

public class PrintN {
    public static void main(String [] args) {
        int n = 5;
        OneToN(n);
    }
    static void OneToN(int n){
            //base condition.
            if (n == 0) {
                return;
            }
        System.out.print(" " + n);
            OneToN(n - 1);
            //It prints the numbers while data is removing from the stack.
            System.out.print(" " + n);
        }
    }

