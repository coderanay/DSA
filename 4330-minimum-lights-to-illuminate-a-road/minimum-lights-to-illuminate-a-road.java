class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int cnt = 0;
        int cumSum = 0;

        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);

                diff[l]++;
                diff[r + 1]--;
            }
        }

        for (int i = 0; i < n; i++) {
            cumSum += diff[i];

            if (cumSum == 0) {
                cnt++;
                cumSum++;

                int r = Math.min(n - 1, i + 2);

                if (r + 1 < n) {
                    diff[r + 1]--;
                }
            }
        }

        return cnt;
    }
}