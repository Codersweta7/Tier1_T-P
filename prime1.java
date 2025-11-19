import java.util.Scanner;

public class prime1{
  public static void main(String[] args){
    
    Scanner sc=new Scanner(System.in);
    int num=sc.nextInt();
    int flag=0;
    for(int i=2;i<=Math.sqrt(num);i++){
      if(num%i==0){
        flag=1;
        break;
      }
      else{
        flag=0;
      }

      sc.close();


    }
    if(flag==0){
      System.out.println("Number is prime");
    }
    else{
      System.out.println("Number is not prime");
    }
  }
}