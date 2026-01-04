import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class KevinBacon {
    private static Graph graph = new Graph();
    private static String mainActor;

    // bacon numbers' values for output table
    private static int[] baconNumbers = new int[10];

    // bacon numbers for each actor/actress
    private static int[] distance;

    private static ActorFilmPath[] actorFilmPaths;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the absolute path of the movies.txt file: ");
        String absolutePathOfMovieFile = scanner.nextLine();

        fileExistenceControl(absolutePathOfMovieFile);

        System.out.print("Enter the absolute path of the test-sample.txt file: ");
        String absolutePathOfTestSampleFile = scanner.nextLine();

        fileExistenceControl(absolutePathOfTestSampleFile);

        // graph construction
        constructGraph(absolutePathOfMovieFile);

        // entering the main actor
        System.out.print("Enter the main actor: ");
        mainActor = scanner.nextLine();

        // BFS applying to the current graph
        bfs();

        // print table
        printDistributionTable(mainActor.substring(0, mainActor.indexOf(",")));

        // print bacon numbers and the chains for each actor in the file.
        printBaconNumbersAndChains(absolutePathOfTestSampleFile);
    }

    private static void fileExistenceControl(String absolutePathOfMovieFile) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(absolutePathOfMovieFile));
        } catch (IOException e) {
            System.out.println("Please enter the name of the file correctly. There is no file path called "+absolutePathOfMovieFile);
            System.exit(2);
        }
    }

    public static void bfs() {
        // distance is defined
        distance = new int[graph.getAdjacencyMatrix().length];
        actorFilmPaths = new ActorFilmPath[graph.getAdjacencyMatrix().length];

        // assign default values for each object of actorFilmPaths
        preprocessingActorFilmPaths();

        Arrays.fill(distance, Integer.MAX_VALUE);

        Queue<Integer> queue = new LinkedList<>();

        // if the entered actor/actress name is not valid, the program is shut down.
        if (graph.getActorNames().get(mainActor) == null){
            System.out.println("Please enter the name of the actor/actress correctly." +
                    " There is no actor/actress called " + mainActor + " in the movies.txt");
            System.exit(0);
        }

        // Start vertex
        distance[graph.getActorNames().get(mainActor)] = 0;
        queue.add(graph.getActorNames().get(mainActor));

        while (!queue.isEmpty()) {
            int u = queue.poll();

            // scan each adjacent of u
            for (int v = 0; v < graph.getAdjacencyMatrix().length; v++) {

                // if it is not null, it means there is a film connects two players directly.
                if (graph.getAdjacencyMatrix()[u][v] != null && distance[v] == Integer.MAX_VALUE) {
                    distance[v] = distance[u] + 1;

                    // set selected actor's parent
                    actorFilmPaths[v].setActorParent(graph.getActorIndexToNames().get(u));

                    queue.add(v);
                }
            }
        }

        computeBaconNumbers(distance);

    }

    public static void preprocessingActorFilmPaths() {

        for (int i = 0; i < actorFilmPaths.length; i++) {
            actorFilmPaths[i] = new ActorFilmPath();
            actorFilmPaths[i].setActorIndex(i);
            actorFilmPaths[i].setAssociatedActors(new ArrayList<>());
        }
    }

    public static void printDistributionTable(String substring) {

        System.out.println(substring + " number\t\tFrequency");
        System.out.println("-----------------------");
        System.out.println("0\t\t\t\t" + baconNumbers[0]);
        System.out.println("1\t\t\t\t" + baconNumbers[1]);
        System.out.println("2\t\t\t\t"+ baconNumbers[2]);
        System.out.println("3\t\t\t\t"+ baconNumbers[3]);
        System.out.println("4\t\t\t\t"+ baconNumbers[4]);
        System.out.println("5\t\t\t\t"+ baconNumbers[5]);
        System.out.println("6\t\t\t\t"+ baconNumbers[6]);
        System.out.println("7\t\t\t\t"+ baconNumbers[7]);
        System.out.println("8\t\t\t\t"+ baconNumbers[8]);
        System.out.println("infinity\t\t"+ baconNumbers[9]);
        System.out.println();
    }

    public static void printBaconNumbersAndChains(String fileName) {

        // calculate the size of adjacency matrix
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = reader.readLine()) != null) {
                calculatingBaconNumberAndChain(line);
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void calculatingBaconNumberAndChain(String actorName) {


        // Bacon number
        if(distance[graph.getActorNames().get(actorName)] == Integer.MAX_VALUE){
            // Bacon number
            System.out.println(actorName + " has a "+ mainActor.substring(0,mainActor.indexOf(",")) + " number of infinity");
            System.out.println("No path exists");
        }else{
            System.out.println(actorName + " has a "+ mainActor.substring(0,mainActor.indexOf(",")) + " number of " + distance[graph.getActorNames().get(actorName)]);
        }

        // chain
        // processing actor's index
        int index = graph.getActorNames().get(actorName);
        actorFilmPaths[index].setAssociatedActors(new ArrayList<>());
        actorFilmPaths[index].setAssociatedFilms(new ArrayList<>());

        int currentIndex = index;

        while(true){

            if(actorFilmPaths[currentIndex].getActorParent() == null){
                break;
            }

            if(actorFilmPaths[currentIndex].getActorParent().equals(mainActor)){
                actorFilmPaths[index].getAssociatedActors().add(mainActor);
                actorFilmPaths[index].getAssociatedFilms().add(graph.getAdjacencyMatrix()[currentIndex][graph.getActorNames().get(actorFilmPaths[currentIndex].getActorParent())]);
                break;
            }

            // issue
            actorFilmPaths[index].getAssociatedActors().add(actorFilmPaths[currentIndex].getActorParent());
            actorFilmPaths[index].getAssociatedFilms().add(graph.getAdjacencyMatrix()[currentIndex][graph.getActorNames().get(actorFilmPaths[currentIndex].getActorParent())]);
            currentIndex = graph.getActorNames().get(actorFilmPaths[currentIndex].getActorParent());

        }

        printChainHierarchy(actorName);

        System.out.println();
    }

    public static void printChainHierarchy(String actorName) {

        String firstActor = actorName;
        String secondActor;
        int index = graph.getActorNames().get(actorName);

        for (int i = 0; i < actorFilmPaths[index].getAssociatedFilms().size(); i++) {
            secondActor = actorFilmPaths[index].getAssociatedActors().get(i);
            System.out.println(firstActor + " was in \""+ actorFilmPaths[index].getAssociatedFilms().get(i) + "\" with "+ secondActor);
            firstActor = secondActor;
        }

    }

    public static void computeBaconNumbers(int[] distance){

        for (int i = 0; i < distance.length; i++) {

            if (distance[i] != Integer.MAX_VALUE && distance[i] >= 9){

            }else{
                if(distance[i] == Integer.MAX_VALUE){
                    baconNumbers[9]++;
                }else{
                    baconNumbers[distance[i]]++;
                }
            }
        }

    }

    public static void constructGraph(String inputFileName){

        // calculate the size of adjacency matrix
        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputFileName));
            String line;

            while ((line = reader.readLine()) != null) {
                calculateNumberOfActors(line);
            }

            graph.setAdjacencyMatrixSize();

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // create the graph
        try {
            BufferedReader reader = new BufferedReader(new FileReader(inputFileName));
            String line;

            while ((line = reader.readLine()) != null) {
                processEachLine(line);
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static void calculateNumberOfActors(String line){
        Film film = new Film();

        boolean isFirstSlashCome = false;
        int startFlashIndex = 0;
        int endFlashIndex = -1;

        for (int i = 0; i < line.length(); i++) {

            if(line.charAt(i) == '/'){
                startFlashIndex = endFlashIndex + 1;
                endFlashIndex = i;

                if(!isFirstSlashCome){
                    film.setName(line.substring(startFlashIndex,endFlashIndex));
                    isFirstSlashCome = true;
                    continue;
                }
                addNewActor(line.substring(startFlashIndex, endFlashIndex));
            }
        }

        addNewActor(line.substring(endFlashIndex+1));
    }

    public static void processEachLine(String line){
        Film film = new Film();

        ArrayList<String> actorsForEachLine = new ArrayList<>();

        boolean isFirstSlashCome = false;
        int startFlashIndex = 0;
        int endFlashIndex = -1;

        for (int i = 0; i < line.length(); i++) {

            if(line.charAt(i) == '/'){
                startFlashIndex = endFlashIndex + 1;
                endFlashIndex = i;

                if(!isFirstSlashCome){
                    film.setName(line.substring(startFlashIndex,endFlashIndex));
                    isFirstSlashCome = true;
                    continue;
                }
                actorsForEachLine.add(line.substring(startFlashIndex, endFlashIndex));
            }
        }

        actorsForEachLine.add(line.substring(endFlashIndex+1));

        updateAdjacencyMatrixOfGraph(actorsForEachLine, film.getName());
    }

    public static void updateAdjacencyMatrixOfGraph(ArrayList<String> actorsForEachLine, String filmName) {

        for (int i = 0; i < actorsForEachLine.size(); i++) {
            for (int j = 0; j < actorsForEachLine.size(); j++) {

                // if it is same, then ignore it.
                if(i == j){
                    continue;
                }

                graph.updateAdjacencyMatrix(actorsForEachLine.get(i), actorsForEachLine.get(j), filmName);
            }
        }

    }

    // Each actor is a vertice.
    public static void addNewActor(String actorName){

        if(!graph.getActorNames().containsKey(actorName)){
            graph.addNewActor(actorName);
        }

    }
}