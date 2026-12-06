// Last updated: 12/6/2026, 9:43:55 PM
1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        Map<Integer, List<Integer>> graph = new HashMap<>();
4        Map<Integer, Integer> in = new HashMap<>();
5        Map<Integer, Integer> out = new HashMap<>();
6
7        for (int[] p : pairs) {
8            graph.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
9
10            out.put(p[0], out.getOrDefault(p[0], 0) + 1);
11            in.put(p[1], in.getOrDefault(p[1], 0) + 1);
12        }
13
14        int start = pairs[0][0];
15
16        for (int node : out.keySet()) {
17            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
18                start = node;
19                break;
20            }
21        }
22
23        Stack<Integer> st = new Stack<>();
24        List<Integer> path = new ArrayList<>();
25
26        st.push(start);
27
28        while (!st.isEmpty()) {
29            int node = st.peek();
30
31            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
32                st.push(graph.get(node).remove(graph.get(node).size() - 1));
33            } else {
34                path.add(st.pop());
35            }
36        }
37
38        Collections.reverse(path);
39
40        int[][] ans = new int[pairs.length][2];
41
42        for (int i = 0; i < pairs.length; i++) {
43            ans[i][0] = path.get(i);
44            ans[i][1] = path.get(i + 1);
45        }
46
47        return ans;
48    }
49}
50