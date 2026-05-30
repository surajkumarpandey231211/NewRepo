//    1 
//   1 1 
//  1 2 1 
// 1 3 3 1 

public class PascalsTrangle {
    public static void main(String[] args) {
        int n=4;
        int space=n-1;
        
        for(int i=0; i<n; i++){
            for(int j=1; j<=space; j++){
                System.out.print(" ");
            }
            int num=1;
            for(int  k=0; k<=i; k++){
                System.out.print(num+" ");
                num=num*(i-k)/(k+1);
            }
            space--;
            System.out.println();
        }

    }
}
