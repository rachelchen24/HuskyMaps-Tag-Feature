package tags;

import java.util.ArrayList;
import java.util.List;
import org.locationtech.spatial4j.shape.Point;


public class Tag {

    private String name;
    private List<Point> locations;


    public Tag(String name){
        this.name = name;
        this.locations = new ArrayList<>();
    }

    public void addLocation(Point p){
        locations.add(p);
    }


    public void removeLocation(Point p){
        locations.remove(p);
    }

    public String getName(){
        return name;
    }

    public List<Point> getLocations(){
        return locations;
    }



}
