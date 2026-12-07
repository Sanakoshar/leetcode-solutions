class Solution {
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') continue;

            // Already fed by bucket on left
            if (i > 0 && s[i - 1] == 'B') continue;

            // Prefer placing bucket on right
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                buckets++;
            }
            // Otherwise place on left
            else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                buckets++;
            }
            // Impossible to feed this hamster
            else {
                return -1;
            }
        }

        return buckets;
    }
}
