import java.util.*;

public class Task2 {

    static Map<String, List<String>> graph =
            new HashMap<>();


    // 添加边
    static void add(String a, String b) {

        graph.putIfAbsent(
                a,
                new ArrayList<>()
        );

        graph.putIfAbsent(
                b,
                new ArrayList<>()
        );

        graph.get(a).add(b);
    }


    // DFS
    static void DFS(
            String node,
            Set<String> visited
    ) {

        visited.add(node);

        System.out.print(
                node + " "
        );

        for (
                String next :
                graph.get(node)
        ) {

            if (
                    !visited.contains(next)
            ) {

                DFS(
                        next,
                        visited
                );
            }
        }
    }


    // BFS
    static void BFS(
            String start
    ) {

        Queue<String> queue =
                new LinkedList<>();

        Set<String> visited =
                new HashSet<>();

        queue.add(start);

        visited.add(start);

        while (
                !queue.isEmpty()
        ) {

            String current =
                    queue.poll();

            System.out.print(
                    current + " "
            );

            for (
                    String next :
                    graph.get(current)
            ) {

                if (
                        !visited.contains(next)
                ) {

                    visited.add(next);

                    queue.add(next);
                }
            }
        }
    }


    public static void main(
            String[] args
    ) {

        // 图（无向）
        add("D", "A");
        add("A", "D");

        add("D", "C");
        add("C", "D");

        add("D", "E");
        add("E", "D");

        add("D", "F");
        add("F", "D");

        add("A", "B");
        add("B", "A");


        System.out.print(
                "DFS: "
        );

        DFS(
                "D",
                new HashSet<>()
        );

        System.out.println();


        System.out.print(
                "BFS: "
        );

        BFS("D");
    }
}