public class RowsAndColumnsLoops {
  public static void main(String[] args) {
    // Outer loop.
    for (int row = 1; row <= 2; row++) {
     System.out.println(""); 
      System.out.print(“ ROW: " + row); // Executes 2 times
      
      // Inner loop
      for (int col = 1; col <= 3; col++) {
        System.out.print(" COL: " + col); // Executes 6 times (2 * 3)
      }
    } 
  }
}