package circal_queue;

import java.util.Scanner;

class student {

    public String name;
    public String dept;
    public int id;

    @Override
    public String toString() {
        return "student{" + "name=" + name + ", dept=" + dept + ", id=" + id + '}';
    }
}

class queue {

    int f, r;
    student data[];

    public queue() {
        this(50);
    }

    public queue(int size) {
        f  = 0;
        r =-1;
        data = new student[size];
    }

    boolean isFull() {
        return (r == (r + 1) % data.length);
    }

    boolean isEmpyt() {
        return (f > r);
    }

    public void enq(student val) {
        if (isFull()) {
            System.out.println("the queue is full");
            return;
        }
        r = (r + 1) % data.length;
        data[r] = val;
    }

    public student deqe() {
        if (isEmpyt()) {
            System.out.println("the queue is empty");
            return null;
        }
        int d =f;
        f = (f + 1) % data.length;
        return data[d];
    }

    
    
     public void deleteqe(int id) {
        for (int i = f; i <= r; i++) {
            if (data[i].id == id) {
                for (int j = i; j < r; j++) {
                    data[j] = data[j + 1];
                }
                data[r] = null;
                r--;
            }
        }
    }
    public student getr() {
        if (isEmpyt()) {
            System.out.println("the queue is empty");
            return null;
        }

        return data[r];

    }

    public student getf() {
        if (isEmpyt()) {
            System.out.println("the queue is empty");
            return null;
        }
else
        return data[f];
    }

    public void display() {
        if (isEmpyt()) {
            System.out.println("the queue is empty");
            return;
        }
        for (int i = f; i <= r; i++) {
            System.out.println(data[i]);

        }
    }

}

public class CIRCAL_QUEUE {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
         queue q = new queue();
        do {  
            System.out.println("enter : \n1 to insert to queueu \n2 to display the element in queueu \n3 to delete at the first \n4 to delete of any plase \n5 to get the front \n6 to get the rear ");
          int ch =in.nextInt();
            switch (ch) {
                case 1:
                    
                 student[] s = new student[3];
                   System.out.println("entre the name and id  of"+s.length+" student "); 
        for (int i = 0; i < s.length; i++) {
            s[i] = new student();
            s[i].name = in.next();
           // s[i].dept = in.next();
            s[i].id = in.nextInt();

            q.enq(s[i]);
        }
        break;
                case 2:
        q.display();
        break;
        
                case 3:
                  q.deqe();    
                    break;
                    
                case 4:
                   System.out.println("enter the id of the student to deleted ");   
                    int key = in.nextInt();
                   q. deleteqe(key);  
                    break;
                case 5:          
        System.out.println("the front value : "+q.getf());
        
      break;
        
                case 6:
        System.out.println("the rear value : "+q.getr());
         break;
                default:
                    throw new AssertionError();
            }

        
        } while (true);

    }

}
