class Solution {
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long count(long num, long a, long b, long c,
                       long ab, long ac, long bc, long abc) {
        return (num / a) + (num / b) + (num / c)
             - (num / ab) - (num / ac) - (num / bc)
             + (num / abc);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long la = a, lb = b, lc = c;
        long ab = lcm(la, lb);
        long ac = lcm(la, lc);
        long bc = lcm(lb, lc);
        long abc = lcm(ab, lc);

        long low = 1, high = 2_000_000_000L;
        long ans = high;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (count(mid, la, lb, lc, ab, ac, bc, abc) >= n) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return (int) ans;
    }
}