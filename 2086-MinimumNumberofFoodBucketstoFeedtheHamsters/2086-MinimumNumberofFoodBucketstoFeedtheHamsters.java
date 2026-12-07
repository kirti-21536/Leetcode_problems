// Last updated: 12/7/2026, 9:23:48 PM
1class Solution {
2    public int minimumBuckets(String hamsters) {
3        char[] arr = hamsters.toCharArray();
4        int count = 0;
5
6        for (int i = 0; i < arr.length; i++) {
7            if (arr[i] == 'H') {
8                if (i > 0 && arr[i - 1] == 'B') {
9                    continue;
10                }
11                if (i + 1 < arr.length && arr[i + 1] == '.') {
12                    arr[i + 1] = 'B';
13                    count++;
14                } 
15                else if (i > 0 && arr[i - 1] == '.') {
16                    arr[i - 1] = 'B';
17                    count++;
18                } 
19                else {
20                    return -1;
21                }
22            }
23        }
24
25        return count;
26    }
27}
28