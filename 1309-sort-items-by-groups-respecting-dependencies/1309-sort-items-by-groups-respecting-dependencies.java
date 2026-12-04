
class Solution {

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for(int i = 0; i < n; i++) {
            if(group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        for(int i = 0; i < n; i++) {

            for(int prev : beforeItems.get(i)) {

                if(group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;

                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree, m);

        if(sortedGroups.size() != m) {
            return new int[0];
        }

        List<List<Integer>> groupItems = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            groupItems.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        List<Integer> ans = new ArrayList<>();

        for(int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            List<Integer> sortedItems = topoSort(itemGraph, itemIndegree, items);

            if(sortedItems.size() != items.size()) {
                return new int[0];
            }

            ans.addAll(sortedItems);
        }

        int[] result = new int[n];

        for(int i = 0; i < n; i++) {
            result[i] = ans.get(i);
        }

        return result;
    }

    public List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        int size
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for(int i = 0; i < size; i++) {
            if(indegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while(!queue.isEmpty()) {

            int node = queue.poll();
            ans.add(node);

            for(int adj : graph.get(node)) {

                indegree[adj]--;

                if(indegree[adj] == 0) {
                    queue.add(adj);
                }
            }
        }

        return ans;
    }

    public List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        List<Integer> items
    ) {

        Queue<Integer> queue = new LinkedList<>();

        for(int item : items) {
            if(indegree[item] == 0) {
                queue.add(item);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while(!queue.isEmpty()) {

            int node = queue.poll();
            ans.add(node);

            for(int adj : graph.get(node)) {

                indegree[adj]--;

                if(indegree[adj] == 0) {
                    queue.add(adj);
                }
            }
        }

        return ans;
    }
}
