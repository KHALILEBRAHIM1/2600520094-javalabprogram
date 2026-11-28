package com.pathfinder;

public class PlaceCatalog {

    public static void main(String[] args) {

        // Create Singly Linked List
        SinglyLinkedList list = new SinglyLinkedList();

        // Add campus places
        list.add("Library");
        list.add("Canteen");
        list.add("Computer Lab");
        list.add("Auditorium");
        list.add("Admin Block");

        // Display all places
        System.out.println("===== CAMPUS PLACE CATALOG =====");

        list.display();

        // Total places
        System.out.println("\nTotal Places: 5");

        System.out.println("\nTime Complexity: O(n)");
    }
}