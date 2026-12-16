class Solution {
    public double myPow(double x, int n) {
        long power = n;
        if (power < 0) {
            power = -power;
        }

        double base = x;
        double ans = 1;

        while (power > 0) {
            if (power % 2 != 0) {
                ans *= base;
            }
            base *= base;
            power /= 2;
        }

        return n < 0 ? 1 / ans : ans;
    }
}