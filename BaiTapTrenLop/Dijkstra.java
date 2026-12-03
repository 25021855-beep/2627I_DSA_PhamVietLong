package BaiTapTrenLop;

import java.util.Scanner;

public class Dijkstra {

    public static void dijkstra(int[][] graph, int source) {

        int count = graph.length;

        boolean[] visitedVertex = new boolean[count];

        int[] distance = new int[count];

        int[] P = new int[count];



        for (int i = 0; i < count; i++) {

            visitedVertex[i] = false;

            distance[i] = Integer.MAX_VALUE;

            P[i] = -1;

        }

        distance[source] = 0;



        for (int i = 0; i < count; i++) {

            int u = findMinDistance(distance, visitedVertex);

            if (u == -1) break;

            visitedVertex[u] = true;

            for (int v = 0; v < count; v++) {

                if (!visitedVertex[v] && graph[u][v] != 0

                    && (long) distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];

                    P[v] = u;

                }

            }

        }



        for (int i = 0; i < count; i++) {

            if (i == source) continue;

            System.out.print(source + " -> " + i + ": ");

            if (distance[i] == Integer.MAX_VALUE) {

                System.out.println("No path");

            } else {

                printPath(P, i);

                System.out.println();

            }

        }

    }



    private static int findMinDistance(int[] distance, boolean[] visitedVertex) {

        int minDistance = Integer.MAX_VALUE;

        int minDistanceVertex = -1;

        for (int i = 0; i < distance.length; i++) {

            if (!visitedVertex[i] && distance[i] < minDistance) {

                minDistance = distance[i];

                minDistanceVertex = i;

            }

        }

        return minDistanceVertex;

    }



    private static void printPath(int[] P, int v) {

        if (P[v] != -1) {

            printPath(P, P[v]);

            System.out.print(" -> ");

        }

        System.out.print(v);

    }



    public static void main(String[] args) {

        int[][] graph = {

            {0, 0, 1, 2, 0, 0, 0},

            {0, 0, 2, 0, 0, 3, 0},

            {1, 2, 0, 1, 3, 0, 0},

            {2, 0, 1, 0, 0, 0, 1},

            {0, 0, 3, 0, 0, 2, 0},

            {0, 3, 0, 0, 2, 0, 1},

            {0, 0, 0, 1, 0, 1, 0}

        };

        Scanner sc = new Scanner(System.in);

        int source = sc.nextInt();

        dijkstra(graph, source);

        sc.close();

    }

}