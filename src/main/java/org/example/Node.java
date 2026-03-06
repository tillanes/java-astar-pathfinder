package org.example;

import java.util.ArrayList;

public class Node {

    String name;
    String key;
    double latitude;
    double longitude;
    double f;
    double g = Double.POSITIVE_INFINITY;
    ArrayList<Node> neighbors = new ArrayList<>();
    Node previous;

    public Node(String name, double latitude, double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public void addNeighbor(Node neighbor) {
        this.neighbors.add(neighbor);
    }

    public double calculateH(Node endNode) {
        return Utils.getDistance(this.latitude,this.longitude, endNode.latitude, endNode.longitude);
    }

    public double getLatitude() {
        return latitude;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public ArrayList<Node> getNeighbors() {
        return neighbors;
    }

    public void setPrevious(Node previous) {
        this.previous = previous;
    }

    public String getName() {
        return name;
    }

    public String getKey() {
        return key;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
