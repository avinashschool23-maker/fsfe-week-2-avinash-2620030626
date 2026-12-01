public class ATM {

    static int calculateAmount(int n) {
        if (n == 0)
            return 0;

        return 100 + calculateAmount(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Total Amount: ₹" +
                           calculateAmount(5));
    }
}
