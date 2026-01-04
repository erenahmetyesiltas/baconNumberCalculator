How to Compile and Run the Program

- This program is written in standard Java 17 and requires no external libraries.

1. Open your terminal or command prompt in the directory containing the `.java` files and enter the command "javac KevinBacon.java Graph.java ActorFilmPath.java Film.java"
2. Run "java KevinBacon" command.
3. The run file requests these
   - the absolute path of the movies.txt file (e.g. C:/Users/jack/Desktop/Proj1/movies.txt)
   - the absolute path of the test-sample.txt file (e.g. C:/Users/jack/Desktop/Proj1/test-sample.txt)
   - an actor/actress name to print the outputs according to him/her.
     respectively. Please enter these correctly.
4. After these steps, the program runs successfully.

Assumptions or Design Decisions

1. Graph Representation (Adjacency Matrix)

- Structure: A custom Graph class uses an adjacency matrix (String[][]) to model actor relationships.
- Edge Storage: Unlike a standard boolean matrix, matrix[i][j] stores the name of the movie connecting Actor i and Actor j. If they haven't co-starred, the value is null. This allows for instant retrieval of edge details (movie names) during path reconstruction without a secondary lookup.
- Vertex Mapping: HashMaps are used to map Actor Names (String) to Matrix Indices (Integer) and vice versa for O(1) access time.

2. Algorithm: Breadth-First Search (BFS)

- BFS is chosen as the graph's all the edges' weight is 1 (each co-appearance is 1 step). BFS guarantees finding the shortest path (Kevin Bacon number) in the graph.
- A Queue data structure is used to traverse the graph level by level.

3. Path Reconstruction

- To generate the detailed chain output (e.g., Actor A -> Movie 1 -> Actor B), the program maintains a "Parent Tracking" array (ActorFilmPath[]).
- During BFS, when a neighbor is discovered, the current actor is recorded as the neighbor's parent.
- After BFS, the chain is reconstructed by backtracking from the target actor to the source actor using these parent references.

4. Handling "Infinity"

- The "Infinity" count in the distribution table represents actors who are not connected to the source actor (disjoint components).
- This is calculated by iterating through the distance array after BFS. Any actor whose distance remains Integer.MAX_VALUE is counted towards the infinity category.
