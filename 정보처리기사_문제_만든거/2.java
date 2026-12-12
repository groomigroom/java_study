class OneClass {
    private int i = 1;
    private String ii = "구름";
    private String iii = "구름이는 멍멍";

    public OneClass(int i) {
        this.i = i;
        this.ii = "구름이";
        this.iii = "groomi is groom";
    }

    public void show(int iiii) {
        System.out.print(iiii + i);
    }

    public void show(int iiii, int iiiii) {
        System.out.print(" " + (iiiii + iiii));
    }
}

public class Main {
    public static void main(String[] args) {
        OneClass oneone = new OneClass(3);
        oneone.show(33);
        oneone.show(33, 33);
        oneone.show(33, 332);
        System.out.print("구름이 멍멍");
    }
}
