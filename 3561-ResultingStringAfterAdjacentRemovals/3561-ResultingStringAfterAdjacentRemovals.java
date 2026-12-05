// Last updated: 12/5/2026, 11:21:45 PM
1class Solution {
2    public String resultingString(String s) {
3        StringBuilder st = new StringBuilder();
4
5        for (char c : s.toCharArray()) {
6            if (st.length() > 0) {
7                char last = st.charAt(st.length() - 1);
8
9                int diff = Math.abs(c - last);
10
11                if (diff == 1 || diff == 25) {
12                    st.deleteCharAt(st.length() - 1);
13                    continue;
14                }
15            }
16
17            st.append(c);
18        }
19
20        return st.toString();
21    }
22}
23