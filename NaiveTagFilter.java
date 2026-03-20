package tags;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.locationtech.spatial4j.shape.Point;

public class NaiveTagFilter implements TagFilter{

    private Set<User> users;

    public NaiveTagFilter(){
        this.users = new HashSet<>();
    }


    public void addUser(String userName){
        User found = null;

        for (User curr : users) {
            if (curr.getUsername().equals(userName)) {
                found = curr;     
            }
        }

        if (found == null) {
            found = new User(userName);
            users.add(found);
        }
    }

    public void removeUser(String userName){
        User toRemove = null;
        for (User curr : users) {
            if (curr.getUsername().equals(userName)) {
                toRemove = curr;
            }
        }
        
        users.remove(toRemove);
        
    }

    public void addTag(String username, String tagName, Point location){
        User found = null;

        for (User curr : users) {
            if (curr.getUsername().equals(username)) {
                found = curr;     
            }
        }

        if (found == null) {
            found = new User(username);
            users.add(found);
        }

        found.addTag(tagName, location);
    }

    public void removeLocation(String username, String tagName, Point location){
        for (User curr : users) {
            if (curr.getUsername().equals(username)) {
                curr.removeLocation(tagName, location);
            }
        }

    }


    public void deleteTag(String username, String tagName){
        
        for (User curr : users) {
            if (curr.getUsername().equals(username)) {
                curr.deleteTag(tagName);
            }
        }
    }


    public List<Point> filterIn(String username, String tagName){
        List<Point> result = new ArrayList<>();

        for (User curr : users) {
            if (curr.getUsername().equals(username)) {
                result.addAll(curr.filterIn(tagName));
            }
        }

        return result;


    }


    public List<Point> filterOut(String username, String tagName) {
        List<Point> result = new ArrayList<>();

        for (User curr : users) {
            if (curr.getUsername().equals(username)) {
                result.addAll(curr.filterOut(tagName));
            }
        }

        return result;
    }
}