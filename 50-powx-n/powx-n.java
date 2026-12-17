
class Solution {
    public double myPow(double x, int n) {

        long N = n;

        double ans = pow(x, Math.abs(N));

        if (N < 0) {
            return 1.0 / ans;
        }

        return ans;
    }

    private double pow(double x, long n) {

        if (n == 0) return 1.0;

        double res = pow(x, n / 2);

        res = res * res;

        if (n % 2 == 1) {
            return x * res;
        }

        return res;
    }
}
