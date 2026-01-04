import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class Graph {
    private String[][] adjacencyMatrix;
    private HashMap<String,Integer> actorNames = new HashMap<>();
    private HashMap<Integer, String> actorIndexToNames = new HashMap<>();
    private int actorIndex = 0;

    public void addNewActor(String actorName){
        actorNames.put(actorName,actorIndex);
        actorIndexToNames.put(actorIndex,actorName);
        actorIndex++;
    }

    public void setAdjacencyMatrixSize(){
        adjacencyMatrix = new String[actorNames.size()][actorNames.size()];
    }

    public void updateAdjacencyMatrix(String firstActor, String secondActor, String filmName){

        int rowIndex = actorNames.get(firstActor);
        int columnIndex = actorNames.get(secondActor);

        this.adjacencyMatrix[rowIndex][columnIndex] = filmName;
        this.adjacencyMatrix[columnIndex][rowIndex] = filmName;
    }

    public HashMap<String, Integer> getActorNames() {
        return actorNames;
    }

    public void setActorNames(HashMap<String, Integer> actorNames) {
        this.actorNames = actorNames;
    }

    public String[][] getAdjacencyMatrix() {
        return adjacencyMatrix;
    }

    public void setAdjacencyMatrix(String[][] adjacencyMatrix) {
        this.adjacencyMatrix = adjacencyMatrix;
    }

    public HashMap<Integer, String> getActorIndexToNames() {
        return actorIndexToNames;
    }

    public void setActorIndexToNames(HashMap<Integer, String> actorIndexToNames) {
        this.actorIndexToNames = actorIndexToNames;
    }
}
