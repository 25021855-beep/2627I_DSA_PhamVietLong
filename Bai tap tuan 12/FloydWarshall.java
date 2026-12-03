
import java.util.ArrayList;
import java.util.List;
public class FloydWarshall {
    static final int INF = Integer.MAX_VALUE / 2; // tránh tràn số khi cộng 2 giá trị INF

    private final int n;
    private final int[][] d;
    private final int[][] p;

    public FloydWarshall(int[][] w) {
        n = w.length;
        d = new int[n][n];
        p = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                d[i][j] = w[i][j];
                p[i][j] = -1;
            }
        }
    }
    public void run() {
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (d[i][k] >= INF) continue;
                for (int j = 0; j < n; j++) {
                    if (d[k][j] >= INF) continue;
                    if (d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        p[i][j] = k; 
                    }
                }
            }
        }
    }
    public boolean hasNegativeCycle() {
        for (int i = 0; i < n; i++) {
            if (d[i][i] < 0) return true;
        }
        return false;
    }

    public int distance(int u, int v) {
        return d[u][v];
    }
    public List<Integer> path(int u, int v) {
        List<Integer> res = new ArrayList<>();
        if (d[u][v] >= INF) return res;
        res.add(u);
        build(u, v, res);
        return res;
    }

    private void build(int u, int v, List<Integer> res) {
        int k = p[u][v];
        if (k == -1) {
            if (u != v) res.add(v);
            return;
        }
        build(u, k, res);
        build(k, v, res);
    }

    public void printMatrix(String title, int[][] m) {
        System.out.println(title);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%5s", m[i][j] >= INF ? "INF" : String.valueOf(m[i][j]));
            }
            System.out.println();
        }
    }

    public void printAll() {
        printMatrix("Ma tran khoang cach d:", d);
        printMatrix("Ma tran vet p:", p);
    }

    public void printPath(int u, int v) {
        List<Integer> path = path(u, v);
        if (path.isEmpty()) {
            System.out.println(u + " -> " + v + ": khong co duong di");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < path.size(); i++) {
            if (i > 0) sb.append(" -> ");
            sb.append(path.get(i));
        }
        System.out.println(u + " -> " + v + ": " + sb + "  (do dai = " + d[u][v] + ")");
    }

    public static void main(String[] args) {
        final int X = INF;
        int[][] w = {
            {0, 3, X, 7, X},
            {8, 0, 2, X, X},
            {5, X, 0, 1, X},
            {2, X, X, 0, 4},
            {X, X, X, X, 0}
        };

        FloydWarshall fw = new FloydWarshall(w);
        fw.run();

        if (fw.hasNegativeCycle()) {
            System.out.println("Do thi co chu trinh am!");
            return;
        }

        fw.printAll();
        System.out.println();
        fw.printPath(0, 3);
        fw.printPath(0, 4);
        fw.printPath(1, 0);
        fw.printPath(4, 0);
    }
}