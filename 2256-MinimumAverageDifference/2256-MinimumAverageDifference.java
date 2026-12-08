// Last updated: 12/8/2026, 3:24:45 PM
1class Solution {
2    public int minimumAverageDifference(int[] nums) {
3        int n = nums.length;
4
5        long total = 0;
6        for (int num : nums) {
7            total += num;
8        }
9
10        long prefix = 0;
11        long minDiff = Long.MAX_VALUE;
12        int ans = 0;
13
14        for (int i = 0; i < n; i++) {
15            prefix += nums[i];
16
17            long leftAvg = prefix / (i + 1);
18
19            long rightAvg = 0;
20            if (i != n - 1) {
21                rightAvg = (total - prefix) / (n - i - 1);
22            }
23
24            long diff = Math.abs(leftAvg - rightAvg);
25
26            if (diff < minDiff) {
27                minDiff = diff;
28                ans = i;
29            }
30        }
31
32        return ans;
33    }
34}
35