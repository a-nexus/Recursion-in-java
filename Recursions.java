import java.util.*;


public class Recursions {
    public static void printNumber(int num){
      System.out.println(num);
      if(num==1){
        return;
      }else{
      printNumber(num-1);
    }
}
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("ENTER THE NUMBER WHICH YOU WANT TO PRINT IN DECENDING ORDER:");
        int num=sc.nextInt();
        printNumber(num);

    }
    
}
