import java.util.*;

public class Main {
    public static void main(String[] args) {
      int[] arr1 = new int[6];
      arr1[0] = 0;
      arr1[1] = 2;
      arr1[2] = 3;
      arr1[3] = 4;
      arr1[4] = 5;
      arr1[5] = 22;
      double[] arr2 = new double[12];
      for(int j = 0; j < arr2.length; j++) {
        arr2[j] = j + 1.1;
      }
      for(int i = 0; i < arr2.length; i++) {
        System.out.println(arr2[i]);
      }
    }
}
