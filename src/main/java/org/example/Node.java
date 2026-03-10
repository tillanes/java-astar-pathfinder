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
        return Utils.getDistance(this.latitude, this.longitude, endNode.latitude, endNode.longitude);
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

    public String distanceToPrevious() {
        ArrayList<Node> path = new ArrayList<>();
        Node current = this;
        while (current != null) {
            path.add(0, current);
            current = current.previous;
        }


        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Shortest route (%.2f km):%n", this.g));

        for (int i = 0; i < path.size(); i++) {
            Node node = path.get(i);
            double distFromPrev = 0.00;

            if (i > 0) {
                Node prev = path.get(i - 1);
                distFromPrev = Utils.getDistance(
                        prev.latitude, prev.longitude,
                        node.latitude, node.longitude
                );
            }

            sb.append(String.format("%d. [%s] %-30s %.2f km%n",
                    i + 1,
                    node.key,
                    node.name,
                    distFromPrev
            ));
        }

        return sb.toString();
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
