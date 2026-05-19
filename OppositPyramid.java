//  Print a pattern OppositPyramid like this
// *********
//  *******
//   *****
//    ***
//     *


public class OppositPyramid {
    public static void main(String args[]){
        int n=9;
        int space=0;
        int star=n;
         for(int i=n; i>=1; i--){
            for(int j=1; j<=space; j++){
               System.out.print(" ");
            }
            for(int k=1; k<=star; k++){
                System.out.print("*");
            }
            
            space++;
            star-=2; 
            System.out.println();
         }
    }
}
