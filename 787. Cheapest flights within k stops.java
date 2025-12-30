class Solution {
    private class Edge{
        int dest, wt;
        Edge(int d, int w){
            this.dest = d;
            this.wt = w; //price
        }
    }

    private class Pair{
        int stops, node, dist;
        Pair(int s, int n, int d){
            this.stops = s;
            this.node = n;
            this.dist = d; //cost : from src
        }
    }

    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<Edge> graph[] = new ArrayList[n];
        for(int i=0; i<n; i++){
            graph[i] = new ArrayList<>();
        }

        int m = flights.length;
        for(int i=0; i<m; i++){
            int node = flights[i][0];
            int dest = flights[i][1];
            int wt = flights[i][2]; //price

            graph[node].add(new Edge(dest, wt));
        }

        Queue<Pair> q = new LinkedList<>();
        int dist[] = new int[n];
        for(int i=0; i<n; i++){
            if(i != src) dist[i] = Integer.MAX_VALUE;
        }

        q.add(new Pair(0, src, 0)); // (stopNo., node, cost)
        while(!q.isEmpty()){
            Pair curr = q.remove();
            int stops = curr.stops;
            int node = curr.node;
            int cost = curr.dist;

            if(stops > k) continue;

            for(Edge e : graph[node]){
                int v = e.dest;

                if(cost + e.wt < dist[v] && stops <= k){
                    dist[v] = cost + e.wt;
                    q.add(new Pair(stops+1, v, cost+e.wt));
                }
            }
        }

        if(dist[dst] == Integer.MAX_VALUE) return -1; //if not reached to dst
        return dist[dst];
    }
}