// 1
// 2 2
// 3 3 3
// 4 4 4 4

public class RepeatedNumTrangle {
    public static void main(String[] args) {
        int n=4;
        int star=1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=star; j++){
                System.out.print(i+" ");
            }
            star++;
            System.out.println();
        }
    }
    
}
