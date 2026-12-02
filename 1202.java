class Solution {

    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        List<Character>[] groups = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            groups[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groups[find(i)].add(s.charAt(i));
        }

        for (int i = 0; i < n; i++) {
            Collections.sort(groups[i], Collections.reverseOrder());
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            List<Character> list = groups[find(i)];

            ans.append(list.remove(list.size() - 1));
        }

        return ans.toString();
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
