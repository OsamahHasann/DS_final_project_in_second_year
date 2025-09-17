
package arrytow;
import java.util.Scanner;

public class ArrayTowD {



 
static int [] item ;
 public static int [][] array;

static int row,col;
static int count_row;
static int count_colum;
 
static  Scanner in=new Scanner(System.in);
 
 static void insert(int [][]item){
  System.out.println("Enter the element :");
         for (int i=0;i<item.length;i++)
         for (int j=0;j<item[i].length;j++)
             item[i][j]=in.nextInt();
     }
     
     static void display(int [][]item){
         for (int i=0;i<item.length;i++){
         for (int j=0;j<item[i].length;j++){
         	if (item[i][j] != 0)
         System.out.print(item[i][j]+" ");}
             System.out.println();}
     }
     
     static int[] changToOneArr(int [][]iteme,int row,int col){
         int cont=0;
         int []onedy=new int [row*col];
         for(int i=0;i<row;i++)
            for(int j=0;j<col;j++){
                onedy[cont]=iteme[i][j];
                cont++;
                if(cont==(row*col))
                    break;
            }
         return onedy;
     }
     
     static int[][] changToTowArr(int []arrr,int row,int col){
         int [][] no= new int[row][col];
         int o=0;
         for(int i =0 ; i<row ;i++){
             for (int j=0;j<col;j++) {
                 no[i][j]=arrr[o];
                 o++;
             }
         }
         return no;
     }
 
    static int[] delete(int []y,int k){
        int it=y.length;
        for(int i=0;i<it;i++){
            if(k==y[i]){
                for(int j=i;j<it-1;j++){
                y[j]=y[j+1];}
                y[it-1]=0;
                 it--;i--;}}
        return y;}
 
static int [][] delete2(int [][]item , int num){
         
  for (int i = 0;  i<row; i++)
    for (int j = 0;  j<col; j++)
          
             
  if (item[i][j] == num){
int jj = j;                          
for (int k = i; k<row; k++) 	{
  for   (int n = jj ; n < col; n++ )		{
    
if ( k == row-1 && n == col-1) 
   break;  

if (n == col-1 )      
    item[k][n] = item[k+1][0] ;
    
else     
      item[k][n] = item [k][n+1];		}
      jj = 0; 	}
             
item[count_row][count_colum]=0;             
 if (count_colum != 0 )     
  count_colum--;
  
  else 
  count_row--;
  count_colum = col-1;   
  
      j--;    }  
 
 return item;
     }
 
  public static void main (String []args){
 
 System.out.println("Enter the number of row :");
 row=in.nextInt();

 System.out.println("Enter the number of columns :");
col =in.nextInt();

int [][]item = new int [row][col];
count_row = row-1;
count_colum = col-1;
   
insert(item);
display(item);
      System.out.println(" اضغط رقم واحد للحذف من المصفوفه الثنائيه عن طريق تحويلها الى مصفوفه احاديه ثم الحذف ثم تحويلها الى مصفوفه ثنائيه مره اخرى :\nاضغط اثنان للحذف من المصفوفه الثنائية مباشرة دون تحويلها الى احاديه مع العلم ان كلا الطريقتين تعطي نفس الحل  ");
       int choice=in.nextInt();
      System.out.println("enter the value to deleted");
        int k=in.nextInt();
      int [] one;
      switch(choice){
          case 1 :
          one=changToOneArr(item,row,col);
      one= delete(one,k);
        item=changToTowArr(one,row,col);
        display(item);
          break;
          
          case 2 :
          delete2(item,k);
          display(item);
          break;
          
          default:System.out.println();
      }
  }
}



         

