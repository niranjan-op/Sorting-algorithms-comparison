// package recursion;

public class Recursive {
    int PrintNos(int n){
        if(n<=1){
            System.out.println(n);
            return 0;
        }
        else{
            PrintNos(n-1);
            System.out.println(n+" ");
        }
        return 0;
    }
    int factorial (int n){
        if(n <= 1){
            return 1;
        }
        else{
            return n * factorial(n-1);
        }
    }
    public static void main(String[] args) {
        Recursive n = new Recursive();
        System.out.println(n.factorial(5));
    }
}
