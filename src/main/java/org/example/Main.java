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
		//printar ut våra noder och väljer sortering
		UI.choseSorting(graph);
		//Hanterar user input
		UI.choseNode(graph);


		/*
		Node startNode = graph.get(0);

		Node endNode = graph.get(2);

		Route route = new Route();
		ArrayList<Node> result = route.aStar(startNode, endNode);

		for (Node node: result)
			System.out.println(node.getName());

		//System.exit(0);
		*/



	}
}

