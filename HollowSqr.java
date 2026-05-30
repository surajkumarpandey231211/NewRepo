
// * * * *
// *     *
// *     *
// * * * *

public class HollowSqr {
    public static void main(String[] args) {
        int n=4;
        int star=n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=star; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            // star++;
            System.out.println();
        }
    }
}
