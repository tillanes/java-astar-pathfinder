package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Route {

    public ArrayList<Node> bestrout = new ArrayList<>();



    public ArrayList<Node> aStar(Node start, Node end) {
        Set<Node> openNodes = new HashSet<>();
        openNodes.add(start);
        start.g = 0;
        start.f = start.calculateH(end);

        while (!openNodes.isEmpty()) {

            Node current = null;
            for (Node node : openNodes) {
                if (current == null || node.f < current.f) current = node;
            }


            if (current == end) {
                while (current != start) {
                    bestrout.add(0, current);
                    current = current.previous;
                }
                bestrout.add(0, start);
                return bestrout;
            }

            openNodes.remove(current);


            for (Node neighbor : current.neighbors) {
                double checkG = current.g + current.calculateH(neighbor);

                if (checkG < neighbor.g) {
                    neighbor.previous = current;
                    neighbor.g = checkG;
                    neighbor.f = neighbor.g + neighbor.calculateH(end);

                    if (!openNodes.contains(neighbor)) {
                        openNodes.add(neighbor);
                    }
                }
            }
        }

        return null;
    }



}

