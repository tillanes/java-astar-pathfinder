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
