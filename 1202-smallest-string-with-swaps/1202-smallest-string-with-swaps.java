class Solution {
    int find(int u, int parent[]) {
        if (parent[u] == u) return u;
        return parent[u] = find(parent[u], parent);
    }

    void union(int u, int v, int parent[], int size[]) {
        int pu = find(u, parent);
        int pv = find(v, parent);

        if (pu == pv) return;
        if (size[pu] < size[pv]) {
            parent[pu] = pv;
            size[pv] += size[pu];
        } else {
            parent[pv] = pu;
            size[pu] += size[pv];
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        int parent[] = new int[n];
        int size[] = new int[n];


        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        for (List<Integer> pair : pairs) {
            int u = pair.get(0);
            int v = pair.get(1);
            union(u, v, parent, size);
        }

        Map<Integer, int[]> map = new HashMap<>();
        Map<Integer, Integer> pointer = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            find(i, parent);         
            int par = parent[i];
            map.putIfAbsent(par, new int[26]);
            map.get(par)[c - 'a']++;
            pointer.put(par, 0);
        }

        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < n; i++) {
            int par = parent[i];
            int currPointer = pointer.get(par);
            int tempArr[] = map.get(par);

            while (tempArr[currPointer] == 0) {
                currPointer++;
            }
            tempArr[currPointer]--;

            pointer.put(par, currPointer);

            char temp = (char) ('a' + currPointer);
            sb.append(temp);
        }

        return sb.toString();
    }
}