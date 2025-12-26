package JobSheet1;


import javax.swing.JFrame;

// instansiasi 
public class ContohJFrame2 {
    public ContohJFrame2 () {
        JFrame JF = new JFrame();
        JF.setSize(400, 300);
        JF.setTitle("JFrame 2");
        JF.setVisible(true);
        JF.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    public static void main(String[] args) {
        new ContohJFrame2();
    }
}
