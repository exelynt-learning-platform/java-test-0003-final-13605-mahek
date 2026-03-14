public class BinaryPattern {
    public static void main(String[] args) {
        int n = 6;
        
        for (int i = 1; i <= n; i++) {
            // If row number is odd → start with 1
            // If row number is even → start with 0
            int start = (i % 2 == 1) ? 1 : 0;
            
            for (int j = 1; j <= i; j++) {
                System.out.print(start);
                if (j < i) System.out.print(" ");   // space between numbers only
                start = 1 - start;  // toggle 0 ↔ 1
            }
            System.out.println();
        }
    }
}