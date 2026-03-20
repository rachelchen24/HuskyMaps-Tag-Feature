package tags;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.ShapeFactory;
import tags.PointNode;

import java.util.*;

public class OptimizedTag {

    private String name;
    private Point start;
    private Map<Point, Integer> pointsToIndex = new HashMap<>();
    private Map<Integer, PointNode> indexToPoints = new HashMap<>();
    private int size;

    private Point createPoint(double latitude, double longitude) {
        SpatialContext context = SpatialContext.GEO;
        ShapeFactory factory = context.getShapeFactory();
        return factory.pointLatLon(latitude, longitude);
    }

    public OptimizedTag(String name){
        this.name = name;
        this.start = createPoint(0, 0);
    }

    public void addLocation(Point p){
        size += 1;
        PointNode newPoint = new PointNode(p, distTo(start, p));
        pointsToIndex.put(p, size-1);
        indexToPoints.put(size-1, newPoint);
        swim(size-1);
    }

    public void removeLocation(Point p){
        if (pointsToIndex.get(p) == null) {
            // do nothing
        } else {
            sink(pointsToIndex.get(p));
            pointsToIndex.remove(p);
            indexToPoints.remove(size - 1);
            size -= 1;
        }
    }

    private void sink(int index) {
        while (2 * index <= size) {
            int newIndex = 2 * index;
            if (newIndex < size && greater(newIndex, newIndex + 1)) {
                newIndex ++;
            } if (!greater(index, newIndex)) {
                break;
            }
            exch(indexToPoints.get(index), indexToPoints.get(newIndex));
            index = newIndex;
        }
    }

    private void swim(int index) {
        while (index > 1 && greater(index/2, index)) {
            exch(indexToPoints.get(index/2), indexToPoints.get(index));
            index = index / 2;
        }
    }

    private boolean greater(int index1, int index2) {
        // checks which PointNode has a greater distTo 
        return indexToPoints.get(index1).getDist() > indexToPoints.get(index2).getDist();
    }

    private void exch(PointNode p1, PointNode p2) {
        // get index of p2, so we can get the point
        int indexP1 = pointsToIndex.get(p1.getPoint());

        // save index of p1
        int indexP2 = pointsToIndex.get(p2.getPoint());

        // save p2
        PointNode swap = indexToPoints.get(indexP2);

        //switch p1
        pointsToIndex.put(p1.getPoint(), indexP2);
        indexToPoints.put(indexP2, p1);

        // set p2
        pointsToIndex.put(swap.getPoint(), indexP1);
        indexToPoints.put(indexP1, swap);
    }

    public String getName(){
        return name;
    }

    public Set<Point> getLocations(){
        return pointsToIndex.keySet();
    }

    private double distTo(Point start, Point next) {
        return Math.sqrt(Math.pow((start.getX() - next.getX()), 2) + Math.pow((start.getY() - next.getY()), 2));
    }

    public void addAll(List<Point> filteredList) {
        for (Point p : pointsToIndex.keySet()) {
            filteredList.add(p);
        }
    }
}
