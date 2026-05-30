// *
// * *
// *   *
// * * * *

public class HollowTrangle {
    public static void main(String[] args) {
        int n=4;
        int star=n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=star; j++){
                if(j==1 || i==n || i==j){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
