package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

/**
 * Projekt 1 - ruttsökning med A*
 * <p>
 * Datastrukturer och algoritmer
 * <p>
 * Programmeringsteam:
 *
 */
public class Main {
    public static void main(String[] args) {
        while (true) {
            //Skapar våra noder och grannar sparar de i graph variabel

            ArrayList<Node> graph = GraphData.createGraph();

            //printar ut våra noder och väljer sortering
            UI.choseSorting(graph);
            //Hanterar user input
            UI.choseNode(graph);
            //Om användaren vill inte göra en ny sökning så break
            if (!UI.repeat()) {
                break;
            }
        }
        System.out.println("Bye!");
    }
}

