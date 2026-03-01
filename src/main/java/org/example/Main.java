package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

/**
 * Projekt 1 - ruttsökning med A*
 *
 * Datastrukturer och algoritmer
 *
 * Programmeringsteam:
 *
 */
public class Main {
	public static void main(String[] args) {
		//Skapar våra noder och grannar sparar de i graph variabel
		ArrayList<Node> graph = GraphData.createGraph();
		//printar ut våra noder
		Utils.listNodesAndLinks(graph);
		//Hanterar user input
		UI.choseNode(graph);
	}
}

