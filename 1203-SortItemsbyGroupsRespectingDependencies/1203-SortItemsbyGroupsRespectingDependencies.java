// Last updated: 12/3/2026, 9:47:58 PM
1class Solution {
2    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
3
4        for (int i = 0; i < n; i++) {
5            if (group[i] == -1) {
6                group[i] = m++;
7            }
8        }
9
10        List<Integer>[] itemGraph = new ArrayList[n];
11        List<Integer>[] groupGraph = new ArrayList[m];
12
13        for (int i = 0; i < n; i++) {
14            itemGraph[i] = new ArrayList<>();
15        }
16
17        for (int i = 0; i < m; i++) {
18            groupGraph[i] = new ArrayList<>();
19        }
20
21        int[] itemIndegree = new int[n];
22        int[] groupIndegree = new int[m];
23
24        for (int i = 0; i < n; i++) {
25            for (int prev : beforeItems.get(i)) {
26
27                itemGraph[prev].add(i);
28                itemIndegree[i]++;
29
30                if (group[prev] != group[i]) {
31                    groupGraph[group[prev]].add(group[i]);
32                    groupIndegree[group[i]]++;
33                }
34            }
35        }
36
37        List<Integer> itemOrder = topo(itemGraph, itemIndegree, n);
38        List<Integer> groupOrder = topo(groupGraph, groupIndegree, m);
39
40        if (itemOrder.size() != n || groupOrder.size() != m) {
41            return new int[0];
42        }
43
44        List<Integer>[] groups = new ArrayList[m];
45
46        for (int i = 0; i < m; i++) {
47            groups[i] = new ArrayList<>();
48        }
49
50        for (int item : itemOrder) {
51            groups[group[item]].add(item);
52        }
53
54        List<Integer> ans = new ArrayList<>();
55
56        for (int g : groupOrder) {
57            ans.addAll(groups[g]);
58        }
59
60        return ans.stream().mapToInt(Integer::intValue).toArray();
61    }
62
63    List<Integer> topo(List<Integer>[] graph, int[] indegree, int size) {
64
65        Queue<Integer> q = new LinkedList<>();
66
67        for (int i = 0; i < size; i++) {
68            if (indegree[i] == 0) {
69                q.add(i);
70            }
71        }
72
73        List<Integer> order = new ArrayList<>();
74
75        while (!q.isEmpty()) {
76            int u = q.poll();
77            order.add(u);
78
79            for (int v : graph[u]) {
80                indegree[v]--;
81
82                if (indegree[v] == 0) {
83                    q.add(v);
84                }
85            }
86        }
87
88        return order;
89    }
90}
91