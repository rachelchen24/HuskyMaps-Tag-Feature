package tags;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.locationtech.spatial4j.shape.Point;

public class User {
    private String username;
    private Set<Tag> tags;

    public User(String username){
        this.username = username;
        this.tags = new HashSet<>();
        
    }

    public String getUsername(){
        return username;
    }

    public void addTag(String tagName, Point location){
        Tag found = null;

        for (Tag curr : tags) {
            if (curr.getName().equals(tagName)) {
                found = curr;     
            }
        }

        if (found == null) {
            found = new Tag(tagName);
            tags.add(found);
        }

        found.addLocation(location);
    }

    public void removeLocation(String tagName, Point location){
        for (Tag curr : tags) {
            if (curr.getName().equals(tagName)) {
                curr.removeLocation(location);
            }
        }
    }

    public void deleteTag(String tagName){
        Tag toRemove = null;
        for (Tag curr : tags) {
            if (curr.getName().equals(tagName)) {
                toRemove = curr;
            }
        }
        
        tags.remove(toRemove);
        
    }

    public List<Point> filterIn(String tagName){
        List<Point> result = new ArrayList<>();

        for (Tag curr : tags) {
            if (curr.getName().equals(tagName)) {
                result.addAll(curr.getLocations());
            }
        }

        return result;
    }

    public List<Point> filterOut(String tagName) {
        List<Point> result = new ArrayList<>();

        for (Tag curr : tags) {
            if (!curr.getName().equals(tagName)) {
                result.addAll(curr.getLocations());
            }
        }

        return result;
    }
}
