
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class ClockGUI extends JFrame {

    private JPanel bottom;
    private JLabel date_l, time_l;
    private JTextField textField;
    private JButton save;
    private LogGUI logUi;

    public ClockGUI(LogGUI logUi) {
        this.logUi = logUi;
        this.setTitle("Clock");
        this.setLayout(new BorderLayout());

        Update timer = new Update(this);
        Thread t = new Thread(timer);
        t.start();

        date_l = new JLabel("2026/02/23");
        date_l.setFont(new Font("Arial", Font.PLAIN, 20));
        date_l.setHorizontalAlignment(JLabel.CENTER);
        date_l.setBorder(new EmptyBorder(25, 0, 0, 0));

        time_l = new JLabel("67:67:67");
        time_l.setFont(new Font("Arial", Font.BOLD, 50));
        time_l.setHorizontalAlignment(JLabel.CENTER);

        bottom = new JPanel();
        bottom.setLayout(new BorderLayout(5, 5));
        bottom.setBorder(new EmptyBorder(0, 10, 10, 10));
        textField = new JTextField();
        save = new JButton("Save");
        bottom.add(textField, BorderLayout.CENTER);
        bottom.add(save, BorderLayout.EAST);

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String msg = date_l.getText() + " " + time_l.getText() + ": " + textField.getText();
                logUi.updateLog(msg + "\n");
                textField.setText("");
            }
        });

        this.add(date_l, BorderLayout.NORTH);
        this.add(time_l, BorderLayout.CENTER);
        this.add(bottom, BorderLayout.SOUTH);
        this.setSize(400, 225);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                logUi.saveLogs();
            }
        });
    }

    public JLabel getDate_l() {
        return date_l;
    }

    public JLabel getTime_l() {
        return time_l;
    }
}
