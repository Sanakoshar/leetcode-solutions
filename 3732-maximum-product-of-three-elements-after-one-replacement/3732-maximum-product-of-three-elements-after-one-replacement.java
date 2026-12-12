class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        for (int x : nums) {
            long v = x;

            if (v > max1) {
                max3 = max2;
                max2 = max1;
                max1 = v;
            } else if (v > max2) {
                max3 = max2;
                max2 = v;
            } else if (v > max3) {
                max3 = v;
            }

            if (v < min1) {
                min2 = min1;
                min1 = v;
            } else if (v < min2) {
                min2 = v;
            }
        }

        long originalTriple = Math.max(
                max1 * max2 * max3,
                max1 * min1 * min2
        );

        long maxAbsPair = Math.max(
                Math.abs(max1 * max2),
                Math.max(
                        Math.abs(min1 * min2),
                        Math.abs(min1 * max1)
                )
        );

        long replaceCandidate = 100000L * maxAbsPair;

        return Math.max(originalTriple, replaceCandidate);
    }
}