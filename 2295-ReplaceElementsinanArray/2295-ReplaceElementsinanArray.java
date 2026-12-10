// Last updated: 12/10/2026, 7:55:16 AM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4
5        for (int i = 0; i < nums.length; i++) {
6            map.put(nums[i], i);
7        }
8
9        for (int[] op : operations) {
10            int oldVal = op[0];
11            int newVal = op[1];
12
13            int index = map.get(oldVal);
14
15            map.remove(oldVal);
16            map.put(newVal, index);
17        }
18
19        for (int i = 0; i < nums.length; i++) {
20            nums[i] = 0;
21        }
22
23        for (int key : map.keySet()) {
24            nums[map.get(key)] = key;
25        }
26
27        return nums;
28    }
29}
30