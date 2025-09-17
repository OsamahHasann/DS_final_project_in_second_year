package stackadt;

import java.util.Scanner;

class student {

    public String name;
    public int id;
    public String dept;
    public String address;
    public int age;

    public String toString() {
        return "name :" + name + "   id :" + id + "  departrment :" + dept + "  address :" + address + "  age:" + age;
    }
}

public class StackADT {

    

    int top;
    student[] data;

    public StackADT() {
        //  data=new student [50];
        // top=-1;
        this(50);
    }

    public StackADT(int size) {
        this.data = new student[size];
        top = -1;

    }

    public boolean isFull() {
        return (top == data.length - 1);
    }

    public boolean isEmpty() {
        return (top == -1);
    }

    public void push(student val) {
        if (isFull()) {
            System.out.println("stack is overflow ");
            return;
        }
        // top++;
        data[++top] = val;

    }

    public student pop() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return null;
        }
        student d = data[top];
        System.out.print(d);
        top -= 1;

        return d;
        //return data[top--];
    }

    public void delete(int id) {
        for (int i = 0; i <= top; i++) {
            if (data[i].id == id) {
                for (int j = i; j < top; j++) {
                    data[j] = data[j + 1];
                }
                data[top] = null;
                top--;
            }
        }
    }

    public student peek() {
        return (isEmpty() ? null : data[top]);
    }

    public void display() {
        for (int i = top; i >= 0; i--) {
            System.out.print(data[i].toString() + "\n");
        }
    }

    public StackADT transStack() {
        if (isEmpty()) {
            return null;
        }
        StackADT s1 = new StackADT();
        //move main stack to new stack
        while (!isEmpty()) {
            s1.push(pop());
        }
        StackADT s2 = new StackADT();
        //move second stack to new stack
        while (!isEmpty()) {
            s2.push(s1.pop());
        }
        return s2;
    }

    static Scanner in = new Scanner(System.in);

    public static void main(String[] arges) {
        StackADT s = new StackADT();

        do {

            System.out.println("enter :\n 1 to insert to the stack\n 2 to display the stack \n 4 to delete where you want \n 5 to transstack ");

            int ch = in.nextInt();
            switch (ch) {
                case 1:

                    student[] st = new student[3];
                    System.out.println("enter the name and id of stack ");
                    for (int i = 0; i < st.length; i++) {
                        st[i] = new student();
                        st[i].name = in.next();
                        st[i].id = in.nextInt();
//            st[i].dept = in.next();
//            st[i].address = in.next();
//            st[i].age = in.nextInt();
                        s.push(st[i]);
                        break;
                    }
                case 2:
                    
                    s.display();

                    System.out.println();
                    //}
                    break;
//               case 3:
//
//                s.POP();
//
//                    break;
               case 3:
                    System.out.println("enter student id to delete");
                    int k = in.nextInt();
                    s.delete(k);
                    break;
                //   s.display();

                case 4:
                    s.transStack();

                    break;
                default:
                    throw new AssertionError();
            }
        } while (true);

    }

    

}
