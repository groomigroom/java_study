import java.util.*;

class GroomiClass {
  private int num1;
  private double dou1;

  public GroomiClass() {
    this.num1 = 0;
    this.dou1 = 2.3;
  }

  public GroomiClass(int num1) {
    this.num1 = num1;
    this.dou1 = 3.223;
  }

  public GroomiClass(int num1, double dou1) {
    this.num1 = num1;
    this.dou1 = dou1;
  }
}

public class Main {
    public static void main(String[] args) {
      GroomiClass gooroomiii = new GroomiClass(11, 1.1);
      GroomiClass googoogoGo = new GroomiClass();
    }
}
