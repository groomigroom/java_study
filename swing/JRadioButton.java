import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JRadioButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("groomi Radio");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //JRadioButton 생성
        JRadioButton radioButton1 = new JRadioButton("groomi option 1");
        JRadioButton radioButton2 = new JRadioButton("groomi option 2");


        //프레임을 표시
        frame.setVisible(true);
    }
}
