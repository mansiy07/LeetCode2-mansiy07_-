class Solution {
    int[] parent;
    int[] size;
    int find(int x) {
        if(parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
    void union(int a, int b) {
        int ulp_a = find(a);
        int ulp_b = find(b);
        if(ulp_a == ulp_b) return;
        if(size[ulp_a] < size[ulp_b]) {
            parent[ulp_a] = ulp_b;
            size[ulp_b] += size[ulp_a];
        } else {
            parent[ulp_b] = ulp_a;
            size[ulp_a] += size[ulp_b];
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        size = new int[n];
        for(int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }
        for(List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for(int i = 0; i < n; i++) {
            int root = find(i);
            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder ans = new StringBuilder();
        for(int i = 0; i < n; i++) {
            int root = find(i);
            ans.append(map.get(root).poll());
        }
        return ans.toString();
    }
}
