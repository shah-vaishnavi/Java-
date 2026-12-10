import java.util.Scanner;

class UserInput{
    public static void main(String []ar){
        int n1, n2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two integers: ");
        n1 = sc.nextInt() ; 
        n2 = sc.nextInt() ; 
        if(n1>n2){
            int result = n1-n2;  
            System.out.println(" Substraction = "+n1-n2);
        }else{
            int result = n1+n2;
            System.out.println(" Addition = "+result);
        }  

        System.out.println("n1 = "+n1) ;
    }
}