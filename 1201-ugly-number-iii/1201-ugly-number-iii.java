class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = 1;
        long right = 2_000_000_000L;

        while (left < right) {
            long mid = left + (right - left) / 2;
            if (count(mid, a, b, c) >= n)     right = mid;
            else     left = mid + 1;
        }
        return (int) left;
    }
    private long count(long x, long a, long b, long c) {
        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        return x / a + x / b + x / c - x / ab - x / ac - x / bc + x / abc;
    }
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}