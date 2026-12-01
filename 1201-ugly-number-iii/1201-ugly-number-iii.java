
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        long l = 1;
        long r = 2_000_000_000L;

        while (l < r) {

            long m = l + (r - l) / 2;

            long count = m / a + m / b + m / c
                       - m / ab - m / ac - m / bc
                       + m / abc;

            if (count >= n) {
                r = m;
            } else {
                l = m + 1;
            }
        }

        return (int) l;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
