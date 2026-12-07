class Solution {
    public int minimumBuckets(String hamsters) {
        int buckets = 0;
        char[] s = hamsters.toCharArray();

        for (int i = 0; i < s.length; i++) {
            if (s[i] != 'H') continue;
            if (i > 0 && s[i - 1] == 'B') {
                continue;
            }
            if (i + 1 < s.length && s[i + 1] == '.') {
                s[i + 1] = 'B';
                buckets++;
            }
            else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                buckets++;
            }

            else {
                return -1;
            }
        }

        return buckets;
    }
}