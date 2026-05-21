import java.util.*;

class Edge {
  String vertex;
  int weight;

  Edge(String vertex, int weight) {
    this.vertex = vertex;
    this.weight = weight;
  }
}

public class Task1 {

  Map<String, List<Edge>> graph =
          new HashMap<>();

  void add_vertex(String v) {
    graph.putIfAbsent(v,
            new ArrayList<>());
  }

  void add_edge(
          String v,
          String w,
          int weight
  ) {

    graph.get(v)
            .add(new Edge(w, weight));

    graph.get(w)
            .add(new Edge(v, weight));
  }

  void printGraph() {

    for (String v :
            graph.keySet()) {

      System.out.print(v + " -> ");

      for (Edge e :
              graph.get(v)) {

        System.out.print(
                "(" +
                        e.vertex +
                        "," +
                        e.weight +
                        ") "
        );
      }

      System.out.println();
    }
  }

  public static void main(String[] args) {

    Task1 g =
            new Task1();

    String[] nodes =
            {"A","B","C","D","E","F"};

    for (String n : nodes) {
      g.add_vertex(n);
    }

    g.add_edge("B","A",8);
    g.add_edge("C","A",6);
    g.add_edge("D","C",9);
    g.add_edge("E","A",3);
    g.add_edge("F","A",8);
    g.add_edge("D","A",3);
    g.add_edge("D","E",10);
    g.add_edge("D","F",8);

    g.printGraph();
  }
}