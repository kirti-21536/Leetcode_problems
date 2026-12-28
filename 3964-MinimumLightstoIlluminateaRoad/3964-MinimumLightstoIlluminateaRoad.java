// Last updated: 12/28/2026, 11:26:34 AM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] diff = new int[n];
5
6        for (int i = 0; i < n; i++) {
7            int v = lights[i];
8
9            if (v > 0) {
10                int l = Math.max(0, i - v);
11                int r = Math.min(n - 1, i + v);
12
13                diff[l]++;
14
15                if (r + 1 < n) {
16                    diff[r + 1]--;
17                }
18            }
19        }
20
21        int sum = 0;
22        int cnt = 0;
23        int ans = 0;
24
25        for (int i = 0; i < n; i++) {
26            sum += diff[i];
27
28            if (sum == 0) {
29                cnt++;
30            } else {
31                ans += (cnt + 2) / 3;
32                cnt = 0;
33            }
34        }
35
36        ans += (cnt + 2) / 3;
37
38        return ans;
39    }
40}
41