import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[][] arr1 = new int[][]{{1,2,3},{4}};
        int aa = 1;
        aa += arr1[0].length;
        aa += arr1[1].length;
        aa -= arr1[0][1];
        System.out.println(aa);
    }
}
