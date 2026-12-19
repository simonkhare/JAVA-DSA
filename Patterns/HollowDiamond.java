package Patterns;

public class HollowDiamond {
    public static void main(String[] args){
        int n=5;
        //first half of the pattern
        for(int i =1 ; i<=n ;i++){
            //spaces
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //for first row
            if(i==1) {
                System.out.print("*");
            }else{
                //fist star
                System.out.print("*");
                //spaces
                for(int j=1 ; j<=2*i-3 ; j++){
                    System.out.print(" ");
                }
                //last star
                System.out.print("*");
            }
            System.out.println();
        }
        //second half of the pattern
        for(int i = 1 ; i<n ; i++){
            for(int s=1 ; s<=i ; s++) {
                System.out.print(" ");
            }
            if(i==n-1){
                System.out.print("*");
            }else{
                //first star
                System.out.print("*");
                //spaces
                for(int j=1 ; j<=2*(n-i)-3 ; j++){
                    System.out.print(" ");
                }
                //last star
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
