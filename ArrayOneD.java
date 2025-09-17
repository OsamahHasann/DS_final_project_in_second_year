
package data_strucuer;
 import java.util.Scanner;


class arraies{
    static int [] item = new int [5];
    static Scanner in=new Scanner(System.in); 
    
    static void insert(){
        System.out.println("enter the element of array : ");
        for(int i=0; i<item.length;i++){
            item[i]=in.nextInt();}}
    
    static void print(){
        for(int i=0;i<item.length;i++){
            System.out.print(item[i]+"  ");}
    System.out.println();}
    
    static void delete(int k){
        boolean f=false;
        for(int i=0;i<item.length;i++)
            if(k==item[i]){
                f=true;
                for(int j=i;j<item.length-1;j++)
                item[j]=item[j+1];  
            item[item.length-1]=0;}    }
    
   static void sumion (){
    int sum=0;
        for (int i = 0; i < item.length; i++) {
             sum+= item[i];
            }
        System.out.println("the sunion is "+sum);
      System.out.println("the avrage is "+sum/item.length);
   
    }
    
  
            
    
}

public class ArrayOneD {
    
 static Scanner in=new Scanner(System.in); 

    public static void main(String[] args) {
        arraies arr=new arraies();
        do {            
            System.out.println(" 1 to insetr element to arry\n 2 to display\n 3 to getsum the element of array and the avrage \n 4 to delete of array ");  
      int ch=in.nextInt();
            switch (ch) {
                case 1:
     arraies.insert();
     break;
     
                case 2:
       arraies.print();
     break;
                case 3:
            arraies.sumion();
            break;
                case 4:
            System.out.print("enter the value ");
            int k=arraies.in.nextInt();
            arraies.delete(k);
            break;
        
         
                default:
                    throw new AssertionError();
            }
          } while (true);
    }
    
}
