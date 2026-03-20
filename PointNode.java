package tags;

import org.locationtech.spatial4j.context.SpatialContext;
import org.locationtech.spatial4j.shape.Point;
import org.locationtech.spatial4j.shape.ShapeFactory;

import java.util.*;

public class PointNode implements Comparable<PointNode> {
    private Point p;
    private double distTo;
    static int size = 0;

    public PointNode(Point p, double dist) {
        this.p = p;
        this.distTo = dist;
    }

    public Point getPoint() {
        return this.p;
    }

    public double getDist() {
        return this.distTo;
    }

    @Override
    public int compareTo(PointNode other) {
        return Double.compare(this.distTo, other.distTo);
    }
}