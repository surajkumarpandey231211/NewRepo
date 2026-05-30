// 1
// 1 2
// 1 2 3
// 1 2 3 4

public class NumberRTrangle {
    public static void main(String[] args) {
        int n=4;
        int number=1; 
        for(int i=1; i<=n; i++){
            for(int j=1; j<=number; j++){
                System.out.print(j+" ");
            }
            number++;
            System.out.println();
        }
        
    }
}
