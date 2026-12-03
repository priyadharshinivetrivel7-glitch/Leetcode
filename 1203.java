import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[m];

        int[] itemDegree = new int[n];
        int[] groupDegree = new int[m];

        for (int i = 0; i < n; i++)
            itemGraph[i] = new ArrayList<>();

        for (int i = 0; i < m; i++)
            groupGraph[i] = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                itemGraph[prev].add(i);
                itemDegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemDegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupDegree);

        if (itemOrder.size() != n || groupOrder.size() != m)
            return new int[0];

        List<Integer>[] groups = new ArrayList[m];

        for (int i = 0; i < m; i++)
            groups[i] = new ArrayList<>();

        for (int item : itemOrder)
            groups[group[item]].add(item);

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groups[g]) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<Integer>[] graph, int[] degree) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < degree.length; i++) {
            if (degree[i] == 0)
                queue.offer(i);
        }

        while (!queue.isEmpty()) {
            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {
                degree[next]--;

                if (degree[next] == 0)
                    queue.offer(next);
            }
        }

        return result;
    }
}
