
import java.util.*;

class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        int[] parent = new int[n];
        int[] rank = new int[n];

        // Initially, every index is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices using DSU
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1), parent, rank);
        }

        // Store characters according to their connected components
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Build the smallest possible string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i, parent);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }

    // Find operation with path compression
    private int find(int x, int[] parent) {
        if (parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }

    // Union operation by rank
    private void union(int x, int y, int[] parent, int[] rank) {

        int rootX = find(x, parent);
        int rootY = find(y, parent);

        if (rootX == rootY) {
            return;
        }

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }
}
