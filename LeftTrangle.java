// Yadi Star ke pass sapace(Like----("* ") deke banao ge to ye hoga
//    * 
//   * * 
//  * * * 
// * * * *

// Yadi Star ke pass sapace nhi hoga to(like----("*") deke banao ge to ye hoga
//    *
//   **
//  ***
// ****

public class LeftTrangle {
    public static void main(String[] args) {
        int n=4;
        int star=1;
        int space=n-1;
        for(int i=1; i<=n; i++){
            for( int j=1; j<=space; j++){
                System.out.print(" ");
            }
            for(int k=1; k<=star; k++){ 
            System.out.print("*");
            }
            star++;
            space--;
            System.out.println();
        }
       
    }
}