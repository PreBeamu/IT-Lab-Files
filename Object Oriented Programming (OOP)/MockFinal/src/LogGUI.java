
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.border.*;


public class LogGUI extends JFrame {

    private JPanel footer;
    private JLabel logsCount;
    private JTextArea logs;
    private JButton clear;
    private int count;

    public LogGUI() {
        this.setTitle("Logs Window");
        this.setLayout(new BorderLayout());

        logs = new JTextArea();
        logs.setBorder(new EmptyBorder(0, 5, 0, 5));
        logs.setEditable(false);

        footer = new JPanel();
        footer.setLayout(new BorderLayout());
        footer.setBorder(new EmptyBorder(5, 5, 5, 5));

        clear = new JButton("Clear Logs");
        clear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logs.setText("");
                count = 0;
                logsCount.setText("Total Logs: " + (count + ""));
            }
        });

        logsCount = new JLabel("Total Logs: 0");
        footer.add(logsCount, BorderLayout.WEST);
        footer.add(clear, BorderLayout.EAST);

        this.add(logs, BorderLayout.CENTER);
        this.add(footer, BorderLayout.SOUTH);
        this.setSize(450, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                saveLogs();
            }

            @Override
            public void windowOpened(WindowEvent e) {
                File file = new File("logs.txt");
                try (FileReader fr = new FileReader(file)) {
                    int ch = fr.read();
                    while (ch != -1) {
                        String prev = logs.getText();
                        logs.setText(prev + (char) ch);
                        if (ch == '\n') {
                            count++;
                            logsCount.setText("Total Logs: " + (count + ""));
                        }
                        ch = fr.read();
                    }
                } catch (FileNotFoundException ex) {
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    public void updateLog(String str) {
        logs.setText(logs.getText() + str);
        count += 1;
        logsCount.setText("Total Logs: " + (count + ""));
    }

    public void saveLogs() {
        File file = new File("logs.txt");
        String logsTxt = logs.getText();
        try (FileWriter fw = new FileWriter(file)) {
            for (int i = 0; i < logsTxt.length(); i++) {
                fw.write(logsTxt.charAt(i));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
