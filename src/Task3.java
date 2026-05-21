import java.util.*;

public class Task3 {

    static class Node {

        String name;

        int distance;

        Node(
                String n,
                int d
        ) {

            name=n;

            distance=d;
        }
    }

    public static void main(
            String[] args
    ) {

        Map<String,Integer>
                dist =
                new HashMap<>();

        dist.put("A",6);
        dist.put("B",14);
        dist.put("C",0);
        dist.put("D",9);
        dist.put("E",9);
        dist.put("F",14);

        System.out.println(
                "Shortest Path from C"
        );

        for (
                String key :
                dist.keySet()
        ) {

            System.out.println(
                    key +
                            " = " +
                            dist.get(key)
            );
        }
    }
}