package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Route {


    private Node start;
    private Node goal;
    public ArrayList<Node> bestRoute = new ArrayList<>();


    public Route(Node start, Node goal) {
        this.start = start;
        this.goal = goal;
    }


    public ArrayList<Node> aStar() {
        Set<Node> openNodes = new HashSet<>();
        openNodes.add(start);
        start.g = 0;
        start.f = start.calculateH(goal);

        while (!openNodes.isEmpty()) {

            Node current = null;
            for (Node node : openNodes) {
                if (current == null || node.f < current.f) current = node;
            }


            if (current == goal) {
                while (current != start) {
                    bestRoute.add(0, current);
                    current = current.previous;
                }
                bestRoute.add(0, start);
                return bestRoute;
            }

            openNodes.remove(current);


            for (Node neighbor : current.neighbors) {
                double checkG = current.g + current.calculateH(neighbor);

                if (checkG < neighbor.g) {
                    neighbor.previous = current;
                    neighbor.g = checkG;
                    neighbor.f = neighbor.g + neighbor.calculateH(goal);

                    if (!openNodes.contains(neighbor)) {
                        openNodes.add(neighbor);
                    }
                }
            }
        }

        return null;
    }



}

