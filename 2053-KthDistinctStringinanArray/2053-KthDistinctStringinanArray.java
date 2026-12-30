// Last updated: 12/30/2026, 4:32:32 PM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        HashMap<String, Integer> map = new HashMap<>();
4        for(String s:arr){
5            map.put(s, map.getOrDefault(s, 0) + 1);
6        }
7          for (String s : arr) {
8            if (map.get(s) == 1) {
9                k--;
10
11                if (k == 0) {
12                    return s;
13                }
14            }
15        }
16
17        return "";
18        
19    }
20}