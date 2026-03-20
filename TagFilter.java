package tags;

import java.util.List;
import org.locationtech.spatial4j.shape.Point;

public interface TagFilter {

    void addUser(String userName);

    void removeUser(String userName);


    void addTag(String username, String tagName, Point location);

    void removeLocation(String username, String tagName, Point location);

    void deleteTag(String username, String tagName);

    List<Point> filterIn(String username, String tagName);

    List<Point> filterOut(String username, String tagName);
    
}
