// *      *
// **    **
// ***  ***
// ********
// ***  ***
// **    **
// *      *

public class ButterFlyPattern {
    public static void main(String[] args) {
        int n=4;
        int star=1;
        int space=2*(n-1);
        for(int i=1; i<=2*n-1; i++){
            for(int j=1; j<=star; j++){
                System.out.print("*");
            }
            for(int k=1; k<=space; k++){
                System.out.print(" ");
            }
            for(int j=1; j<=star; j++){
                System.out.print("*");
            }
            if(i<n){
                star++;
                space -=2;

            }
            else{
                star--;
                space +=2;
            }
            System.out.println();
        }
    }
}
