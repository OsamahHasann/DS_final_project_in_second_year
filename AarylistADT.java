package aarylistadt;

class arryList {

    int[] data;
    int current;

    public arryList() {
        data = new int[50];
        current = -1;
    }

    public arryList(int size) {
        this.data = new int[size];
        current = -1;

    }

    boolean isEmpty() {
        return (current == -1);
    }

    boolean isFull() {
        return (current == data.length);
    }

    void add(int item) {
        if (isFull()) {
            System.out.print("the arry list is full");
            return;
        }
        data[++current] = item;
    }
    //دالة ارفاق مصفوفه الى قائمه  

    void addarry(int[] item) {
        if (isFull()) {
            System.out.print("the arry list is full");
            return;
        }
        if (item.length + current + 1 <= data.length) {
            for (int i = 0; i < item.length - 2; i++) {
                data[++current] = item[i];
                if (isFull()) {
                    break;
                }

            }
        } else {
            System.out.print("the list don't enouth");
        }
    }

    void display() {
        for (int i = 0; i <= current; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    //حذف القيمه المطلوبه 
    void delete(int key) {
        if (isEmpty()) {
            System.out.print("is empty");
            return;
        }
        for (int i = 0; i <= current; i++) {
            if (data[i] == key) {
                data[i] = data[i + 1];
            }
        }
        current--;
    }
    //الحذف مع التكرار مع ان الدالة تبدو غريبه ولكهنا تؤدي المطلوب   

    int[] delete(int[] y, int k) {
        int it = y.length;
        int f = -1;
        for (int i = 0; i < y.length; i++) {
            if (y[i] == k) {
                f = 0;
                for (int j = i; j < it - 1; j++) {
                    y[j] = y[j + 1];
                }
                it--;
                i--;
            }
        }
        current--;
        f++;
        return y;
    }

    void display(int[] data) {
        for (int i = 0; i < current; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

}

public class AarylistADT {
    //دالة دمج قائمتين 

    arryList concat(arryList k, arryList e) {
        if (k.current + e.current + 1 >= e.data.length) {
            System.out.print("the list not enouth");
            return e;
        } else {
            for (int i = 0; i <= k.current; i++) {
                e.add(k.data[i]);
            }
            return e;
        }
    }

    public static void main(String[] arges) {
        arryList s = new arryList();
        s.add(3);
        s.add(10);
        s.add(10);
        s.add(5);
        s.display();
        int[] d = {3, 10, 10, 5};
        d = s.delete(d, 10);
        System.out.println(" here delete the value 10");
        s.display(d);
        System.out.println("here added arriay to list");
        s.addarry(d);
        s.display();
        arryList s1 = new arryList();
        s1.add(7);
        s1.add(7);
        s1.add(7);
        s1.add(7);
        System.out.println("thes is new list");
        s1.display();
        AarylistADT p = new AarylistADT();
        p.concat(s, s1);
        System.out.println("here after concate tow list");
        s1.display();

    }
}
