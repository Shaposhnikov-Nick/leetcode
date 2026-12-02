public class Solution_69_Sqrtx {
    public static void main(String[] args) {
        var x = 2147483647;
        System.out.println(mySqrt(x));
    }

    /**
     * с помощью бинароного поиска ищем ближайшее число, квадрат которого равен или меньше x
     */
    private static int mySqrt(int x) {
        int lo = 0;
        int hi = x;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long sq = (long) mid * mid;
            if (sq == x) return mid;
            if (sq < x) lo = mid + 1;
            else hi = mid - 1;
        }

        // hi — наибольшее, чей квадрат ≤ x
        return hi;
    }
}


