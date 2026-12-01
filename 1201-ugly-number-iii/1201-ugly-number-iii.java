class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1, high = 2000000000L;

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                    - mid / lcm(a, b)
                    - mid / lcm(a, c)
                    - mid / lcm(b, c)
                    + mid / lcm(lcm(a, b), c);

            if (count >= n)
                high = mid;
            else
                low = mid + 1;
        }

        return (int) low;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}