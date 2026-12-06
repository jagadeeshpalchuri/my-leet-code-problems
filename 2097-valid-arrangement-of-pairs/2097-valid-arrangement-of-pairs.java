import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        // 1. Build the graph and track in-degrees and out-degrees
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // 2. Find the starting node for the Eulerian path
        // If a node has outDegree - inDegree == 1, it must be the start node.
        // Otherwise, it's an Eulerian circuit, so any node with outgoing edges works.
        int startNode = pairs[0][0];
        for (int node : outDegree.keySet()) {
            if (outDegree.get(node) - inDegree.getOrDefault(node, 0) == 1) {
                startNode = node;
                break;
            }
        }

        // 3. Iterative DFS (Hierholzer's Algorithm) to avoid StackOverflowError
        List<int[]> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.removeLast());
            } else {
                stack.pop();
                if (!stack.isEmpty()) {
                    path.add(new int[]{stack.peek(), curr});
                }
            }
        }

        // 4. Reverse the recorded edges to get the correct order
        Collections.reverse(path);
        return path.toArray(new int[pairs.length][2]);
    }
}