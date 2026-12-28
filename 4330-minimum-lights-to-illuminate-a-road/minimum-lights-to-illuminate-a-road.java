class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = (int) Math.min(n - 1L, (long) i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int coverage = 0;
        int newCoveredUntil = -1;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            // Already illuminated
            if (coverage > 0 || i <= newCoveredUntil) {
                continue;
            }

            // Install bulb at i + 1 if possible
            count++;

            int pos = Math.min(i + 1, n - 1);
            newCoveredUntil = Math.min(n - 1, pos + 1);
        }

        return count;
    }
}