import java.util.ArrayList;

public class ActorFilmPath {
    private int actorIndex;
    private String actorParent;
    private ArrayList<String> associatedActors;
    private ArrayList<String> associatedFilms;

    public int getActorIndex() {
        return actorIndex;
    }

    public void setActorIndex(int actorIndex) {
        this.actorIndex = actorIndex;
    }

    public ArrayList<String> getAssociatedActors() {
        return associatedActors;
    }

    public void setAssociatedActors(ArrayList<String> associatedActors) {
        this.associatedActors = associatedActors;
    }

    public ArrayList<String> getAssociatedFilms() {
        return associatedFilms;
    }

    public void setAssociatedFilms(ArrayList<String> associatedFilms) {
        this.associatedFilms = associatedFilms;
    }

    public String getActorParent() {
        return actorParent;
    }

    public void setActorParent(String actorParent) {
        this.actorParent = actorParent;
    }
}
