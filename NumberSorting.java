import java.util.ArrayList;

public class NumberSorting {
    public static void main(String[] args) {
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> prime = new ArrayList<>();

        for (int i = 0; i <= 27; i++){
            if (i % 2 == 0)
                even.add(i);
            else
                odd.add(i);

            if (isPrime(i))
                prime.add(i);
        }

        System.out.println("Even Numbers: " + even);
        System.out.println("Odd Numbers: " + odd);
        System.out.println("Prime Numbers: " + prime);
    }

    public static boolean isPrime(int n){
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++){
            if (n % i == 0)
                return false;
        }
        return true;
    }
}