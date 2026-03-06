package org.example;

import java.util.*;

public class Utils {

    //Metod för att skickar noderna till UI klassen för att printa ut dom.
    public static void listNodesAndLinks(ArrayList<Node> nodes){
        UI.printUI(nodes);
    }

    public static Node getNodeByKey(ArrayList<Node> nodes, String key){
        //Vi loopar igenom alla noder och om vi hittar en key som matchar
        //returneras noden om inget hittas returneras null som gör att
        //programmet crashar i UI klassen choseNode där vi ska ha ett
        // värde för att räkna distance
        for (int i = 0; i < nodes.size(); i++) {
            if(nodes.get(i).getKey().equalsIgnoreCase(key)) return nodes.get(i);
        }
        return null;
    }
    //Insert sort algoritm för namn.
    public static ArrayList<Node> sortNodesByName(ArrayList<Node> nodesOriginal){
        ArrayList<Node> nodes = new ArrayList<>(nodesOriginal);
        int n = nodes.size();
        for (int i = 0; i < n; i++) {
            Node keyNode = nodes.get(i);
            char key = nodes.get(i).getName().charAt(0);
            int j = i - 1;

            while (j >= 0 && nodes.get(j).getName().charAt(0) > key) {
                nodes.set(j + 1, nodes.get(j));
                j = j - 1;
            }
            nodes.set(j + 1, keyNode);
        }
        return nodes;
    }

    //Insert sort algoritm för latitud.
    public static ArrayList<Node> sortNodesByLat(ArrayList<Node> nodesOriginal){
        ArrayList<Node> nodes = new ArrayList<>(nodesOriginal);
        int n = nodes.size();
        for (int i = 0; i < n; i++) {
            Node keyNode = nodes.get(i);
            double keyLat = nodes.get(i).getLatitude();
            int j = i - 1;

            while (j >= 0 && nodes.get(j).getLatitude() < keyLat) {
                nodes.set(j + 1, nodes.get(j));
                j = j - 1;
            }
            nodes.set(j + 1, keyNode);
        }
        return nodes;
    }
    /**
     * Metod för att beräkna distansen mellan två geografiska koordinater
     */
    public static double getDistance( double lat1, double lon1, double lat2, double lon2) {

        // Konvertera grader till radians
        lat1 = lat1 * Math.PI / 180.0;
        lon1 = lon1 * Math.PI / 180.0;
        lat2 = lat2 * Math.PI / 180.0;
        lon2 = lon2 * Math.PI / 180.0;

        // Räkna ut distansen med haversinformeln
        double dlon = lon2 - lon1;
        double dlat = lat2 - lat1;
        double a = Math.pow(Math.sin(dlat / 2), 2)
                + Math.cos(lat1)
                * Math.cos(lat2)
                * Math.pow(Math.sin(dlon / 2),2);
        double c = 2 * Math.asin(Math.sqrt(a));

        // Jordens radie i km
        double r = 6371;
        // returnera resultatet i km
        return(c * r);

    }


}
