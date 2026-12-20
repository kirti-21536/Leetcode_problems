// Last updated: 12/20/2026, 10:50:16 PM
1class Solution {
2    public long subArrayRanges(int[] nums) {
3        long sum = 0;
4
5        for (int i = 0; i < nums.length; i++) {
6            int min = nums[i];
7            int max = nums[i];
8
9            for (int j = i; j < nums.length; j++) {
10                min = Math.min(min, nums[j]);
11                max = Math.max(max, nums[j]);
12
13                sum += (max - min);
14            }
15        }
16
17        return sum;
18    }
19}
20