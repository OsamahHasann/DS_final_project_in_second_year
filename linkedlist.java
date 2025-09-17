package linkedlistadt;

import java.util.Scanner;
 class node{
     int data;
     node next;
    
    public node(int data){
    this.data=data;
    this.next=null;
    }
    public node(int data,node next){
this(data);
this.next=next;
}
 }
public class linkedlist {

     node head;

    public linkedlist() {
        head = null;
    }

    public boolean isEmpty() {
        return head == null;
    }

   public node create(int data) {
        node newnode = new node(data);
        return newnode;
    }

    public void insert(node r) {
       if (head == null) {
            head = r;
        } else {
            r.next = head;
            head = r;
        }

    }

    public node getHead() {
        return head;
    }


   public void display() {
        node temp = head;
        if (temp == null) {
            System.out.println("the list is null"); }
        
        else{
        while (temp != null) {
            System.out.print(temp.data+" ");
            temp = temp.next;
            
        }
        System.out.println();
        }
    }

   public void addFiret(node n) {
        if (isEmpty()) {
            head = n;
            n=head;
            return;
        }
         }

   public void add_mid(int data, int k) {
        node newnode = new node(data);
        int count = 0;
        node temp = head;
        while (temp.next != null) {

            temp = temp.next;
            count++;
            if (count == k - 2) {
                break;
            }
        }
        temp.next = newnode;
        newnode = temp.next.next;

    }

    static Scanner in = new Scanner(System.in);
 
    public static void main(String[] args) {
     linkedlist lis = new linkedlist();
        do {
            System.out.println(" 1 to addion in first \n 2 to display the values \n 3 to addion in plase ");
            int ch = in.nextInt();
            switch (ch) {
                case 1:

                    System.out.println("enter value of new node ");
                    int val1 = in.nextInt();
                    node n = new node(val1);
                    lis.addFiret(n);
                    break;
                case 2:
                    lis.display();
                    break;

                case 3:
                    System.out.println("enter the value of node ");
                    int val2 = in.nextInt();
                    System.out.println("enter the plase of node where you want");
                    int plase = in.nextInt();
                    lis.add_mid(val2, plase);
                    break;
                default:
                    throw new AssertionError();
            }

        } while (true);
    }
}
 