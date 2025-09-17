package double_linkedlist;

import java.util.Scanner;

class node {

    int data;
    node next;
    node prv;

    public node(int data) {
        this.data = data;
        this.next = null;
        this.prv = null;
    }
}

public class Double_linkedlist {

    node start;

    public Double_linkedlist() {
        start = null;
    }

    public node creat(int data) {
        node newnode = new node(data);
        return newnode;
    }

    public void insert(node p) {
        //    node newnode = new node(data) ;  
        if (start == null) {
            start = p;
            p.prv = start;
        } else {
            p.next = start;
            start.prv = p;
            start = p;
        }
    }

    public void add_firest(int data) {
        node newnode = new node(data);
        if (start == null) {
            start = newnode;
        } else {
            newnode.prv = null;
            newnode.next = start;
            start.prv = newnode;
            start = newnode;
        }
    }

    public void add_plase(int p, int data) {
        node newnode = new node(data);
        int count = 0;
        node temp = start;
        while (temp.next != null) {

            temp = temp.next;
            count++;
            if (count == p - 1) 
                break;
            
        }
        temp.prv.next = newnode;
        newnode.prv = temp.prv;
        temp.prv = newnode;
        newnode.next = temp;

        temp = newnode;
    }

    public void add_final(int data) {
        node newnode = new node(data);
        node temp = start;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newnode;
        newnode.prv = temp;
        newnode.next = null;
        temp = newnode;
    }

    public void display() {
        node temp = start;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void del_first() {
        if (start == null) {
            System.out.println("list is empty");
        } else if (start.next == null) {
            start = null;
        } else {
            node temp = start;
            temp = temp.next;
            temp.prv = null;
            start = temp;
        }
    }

    public void del_mid(int c) {
        if (start == null) {
            System.out.println("linked list id rmpty");
        } else {
            node temp = start;
            for (int i = 1; i < c; i++) {
                if (temp.next == null) {
                    System.out.println("the ondex not fpund ");
                    return;
                }

                temp = temp.next;

            }
            if (temp.next == null) {
                temp.prv.next = null;
            } else {
                temp.prv.next = temp.next;
                temp.next.prv = temp.prv;
            }
        }
    }

    public void del_final() {
        if (start == null) {
            System.out.println("linked list id rmpty");
        }
        if (start.next == null) {
            start = null;
        } else {
            node temp = start;

            while (temp.next != null) {
                temp = temp.next;
            }
            temp = temp.prv;
            temp.next = null;

        }
    }

    static Scanner in = new Scanner(System.in);

    public static void main(String[] arges) {
        Double_linkedlist list = new Double_linkedlist();
        do {
            System.out.println(
                    " 1 to creat node"
                    + " \n 2 to display"
                    + "\n 3 to add value in first"
                    + "\n 4 to add value in mid "
                    + "\n 5 to add value in final"
                    + " \n 6 to delete of first"
                    + "\n 7 to delete of mid"
                    + "\n 8 to delete of final");
            int ch = in.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("enter the value of node");
                    int data = in.nextInt();
                    node node1 = list.creat(data);
                    list.insert(node1);

                    break;
                case 2:
                    list.display();
                    break;
                case 3:
                    System.out.println("enter the value of node");
                    int data1 = in.nextInt();
                    list.add_firest(data1);
                    break;
                case 4:
                    System.out.println("enter the value of node");
                    int data2 = in.nextInt();
                    System.out.println("enter the plase of node");
                    int p = in.nextInt();
                    list.add_plase(p, data2);
                    break;
                case 5:
                    System.out.println("enter the value of node");
                    int data3 = in.nextInt();
                    list.add_final(data3);
                    break;
                case 6:
                    list.del_first();
                    break;
                case 7:
                    System.out.println("enter the place of element");
                    int c = in.nextInt();
                    list.del_mid(c);
                    break;
                case 8:
                    list.del_final();
                    break;
                default:
                    //  throw new AssertionError();
                    System.out.println("choice between 1 to 8");
            }
        } while (true);
    }

}
