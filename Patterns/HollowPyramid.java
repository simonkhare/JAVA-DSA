package Patterns;

public class HollowPyramid {
    public static void main(String[] args){
        int n=5;
        //defining rows
        for(int i=1 ; i<=n ;i++){
            //spaces at the beginning
            for(int j=1 ; j<= n-i ; j++){
                System.out.print(" ");
            }
            //for 1st and last row star printing
            if(i==1 || i==n){
                for(int j =1 ; j <= 2*i-1 ; j++){
                    System.out.print("*");
                }
            }else{
                //starting star
                System.out.print("*");
                //spaces btw stars
                for(int s=1 ; s<=2*i-3 ; s++) {
                    System.out.print(" ");
                }
                //last star
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
