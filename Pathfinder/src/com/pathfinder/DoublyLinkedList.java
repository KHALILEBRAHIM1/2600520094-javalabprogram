package com.pathfinder;

public class DoublyLinkedList {

    // Node structure
    class DNode {

        String data;
        DNode prev;
        DNode next;

        DNode(String data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    DNode head;
    DNode tail;

    // Insert a place
    public void add(String place) {

        DNode newNode = new DNode(place);

        if (head == null) {

            head = newNode;
            tail = newNode;

        } else {

            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;

        }
    }

    // Display forward
    public void displayForward() {

        DNode temp = head;

        while (temp != null) {

            System.out.println(temp.data);

            temp = temp.next;
        }
    }

    // Display backward
    public void displayBackward() {

        DNode temp = tail;
    }
}