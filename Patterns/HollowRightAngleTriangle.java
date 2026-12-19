package Patterns;

public class HollowRightAngleTriangle {
    public static void main(String[] args) {
        int n = 7;
        for(int i=1 ; i<=n ;i++){
            // there is no spaces in first 2 rows and last row
            if(i==1 || i==2 || i==n) {
                for (int j = 1; j <= i; j++) {
                    {
                        System.out.print("*");
                    }
                }
            }else{
                // first star
                System.out.print("*");
                //spaces
                for(int j = 1 ; j<= i-2 ;j++){
                    System.out.print(" ");
                }
                // last star
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
