package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class UI {

    public static void inputMsg(String msg){
        System.out.println(msg);
    }
    //Funktion för att hantera user input
    public static void choseNode(ArrayList<Node> nodes){

        //Tar user input för start noden
        String userStart;
        Scanner scnr = new Scanner(System.in);
        UI.inputMsg("Type starting node: ");

        while (true) {
            userStart = scnr.nextLine();

            if (Utils.getNodeByKey(nodes, userStart) != null) {
                break;
            }

            System.out.println("Please enter a valid node:");
        }

        //Tar user input för slut noden
        String userEnd;
        UI.inputMsg("Type destination node: ");
        while (true) {
            userEnd = scnr.nextLine();

            if (Utils.getNodeByKey(nodes, userEnd) != null) {
                break;
            }

            System.out.println("Please enter a valid node:");
        }

        //Räknar avstånd
        double distance = Utils.getNodeByKey(nodes, userStart).calculateH(Utils.getNodeByKey(nodes, userEnd));

        //Printar ut avstånd
        System.out.printf("Geographic distance: %.2f km\n",distance);

        //SAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUEL
        Node startNode = Utils.getNodeByKey(nodes, userStart);
        Node endNode = Utils.getNodeByKey(nodes,userEnd);
        Route route = new Route(startNode,endNode);
        ArrayList<Node> result = route.aStar();
        System.out.println(result.get(result.size() - 1).distanceToPrevious());

        //SAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUELSAMUEL

    }
    //Printar ut UI strukturen och noderna.
    public static void printUI(ArrayList<Node> nodes){
        //Vi printar ut först strukturen så att användaren förstår bättre vad man ser på.
        System.out.printf("%-10s %-20s %s\n", "Node", "Name", "Neighbors");
        //Vi loopar igenom alla noder i ArrayList och anropar en anna funktion för att printa ut varje rad.
        for (int i = 0; i < nodes.size(); i++) {
            //Vi ger funktionen printNodes nodens key, namn och grannarna
            UI.printNodes(nodes.get(i).getKey(),nodes.get(i).getName(),nodes.get(i).getNeighbors());
        }
    }
    public static void printNodes(String node, String name, ArrayList<Node> neighbors){
        //Vi använder stringBuilder för att göra ArraynList av grannar till ett string.
        StringBuilder stringNeighbors = new StringBuilder();
        //Vi loopar igenom ArrayList med grannar och bygger up vår string.
        for (int i = 0; i < neighbors.size(); i++) {
            //Använder append för att lägga till en granne och sätter brackets runt den.
            stringNeighbors.append(" [").append(neighbors.get(i).getKey()).append("]");
        }
        //Vi printar nodens key, namn och grannarna och lägger till brackets
        //runt key för bättre UI.
        System.out.printf("%-12s %-20s %s\n","["+node+"]",name, stringNeighbors);
    }

    public static void choseSorting(ArrayList<Node> nodes) {
        Scanner scnr = new Scanner(System.in);
        int choice = 0;
        //Kollar om user input är 1 eller 2 och spara input.
        while(true){
            UI.inputMsg("Sort nodes A-Ö (1) or North-South (2)?");
            try {
                choice = Integer.parseInt(scnr.nextLine());
                if (choice == 1 || choice == 2) {
                    break;
                } else {
                    System.out.println("Please enter exactly 1 or 2.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
        //Kollar om input är 1 och sorterar enligt namn eller latitud
        //använder funktionen listNodesAndLinks för att visa noderna
        if (choice == 1) Utils.listNodesAndLinks(Utils.sortNodesByName(nodes));
        else if (choice == 2) Utils.listNodesAndLinks(Utils.sortNodesByLat(nodes));
        else if (choice == 2) Utils.listNodesAndLinks(Utils.sortNodesByLat(nodes));
    }

    public static boolean repeat() {
        Scanner scnr = new Scanner(System.in);
        System.out.print("Ny sökning? (y/N): ");

        String answer = scnr.nextLine();

        if (answer.equalsIgnoreCase("y")) {
            return true;
        } else {
            return false;
        }
    }
}
