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

  public GroomiClass(double dou1) {
    this.num1 = 232;
    this.dou1 = dou1;
  }

  public GroomiClass(int num1, double dou1) {
    this.num1 = num1;
    this.dou1 = dou1;
  }

  public void setNum1(int numnum) {
    this.num1 = numnum;
  }

  public int getNum1() {
    return num1;
  }

  public double getDou1() {
    return dou1;
  }
}

public class Main {
    public static void main(String[] args) {
      GroomiClass gooroomiii = new GroomiClass(3, 1.1);
      GroomiClass googoogoGo = new GroomiClass();
      GroomiClass gogoruggogoG = new GroomiClass(111);
      GroomiClass godoingGo = new GroomiClass(2.33);

      double firstHap = 0.1;

      for (int i = 0; i < gooroomiii.getNum1(); i++) {
        firstHap += googoogoGo.getDou1();
        firstHap -= gogoruggogoG.getDou1();
        if (firstHap >= 0) {
          firstHap -= godoingGo.getNum1();
        } else {
          firstHap += godoingGo.getNum1();
        }
      }

      int secondHap = 0;

      for (int j = 0; j < 5; j++) {
        gogoruggogoG.setNum1(j);
        secondHap += gooroomiii.getNum1() - googoogoGo.getNum1() + gogoruggogoG.getNum1() * godoingGo.getNum1();
      }

      secondHap = 0;

      System.out.printf("%.1f", firstHap * secondHap);
    }
}
