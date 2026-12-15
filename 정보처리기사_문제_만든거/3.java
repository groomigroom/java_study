import java.util.*;

class Calculator{
  public double plus (int[] arr1, double[] arr2) {
    return arr1[arr1.length-2] + arr2[arr2.length-3];
  }
  public double plus2 (int[] arr3, double[] arr4) {
    return arr3[arr3.length-4] + arr4[arr4.length-8];
  }
}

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
        if (j < 7) {
          arr2[j] = j + 1.1;
        } else if (j < 9) {
          arr2[j] = j + 1.23;
        }else {
          arr2[j] = 23.4 + j;
        }
        
      }


      // for(int i = 0; i < arr2.length; i++) {
      //   System.out.println(arr2[i]);
      // }

      Calculator groomi1 = new Calculator();

      double plusGroom1Number = groomi1.plus(arr1, arr2);
      double plusGroom1Number2 = groomi1.plus2(arr1, arr2);

      System.out.println(plusGroom1Number + plusGroom1Number2);
    }
}
