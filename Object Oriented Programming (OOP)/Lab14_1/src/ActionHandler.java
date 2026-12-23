
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class ActionHandler implements ActionListener {

    private TextEditor gui;

    public ActionHandler(TextEditor ui) {
        this.gui = ui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (command.equals("New")) {
            gui.getTextDisplay().setText("");
        } else if (command.equals("Open")) {
            JFileChooser fc = new JFileChooser();
            fc.showOpenDialog(gui);
            File file = fc.getSelectedFile();
            // Write
            if (file != null) {
                try (FileReader fr = new FileReader(file)) {
                    int ch = fr.read();
                    while (ch != -1) {
                        String prev = gui.getTextDisplay().getText();
                        gui.getTextDisplay().setText(prev + (char) ch);
                        ch = fr.read();
                    }
                    fr.close();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (command.equals("Save")) {
            JFileChooser fc = new JFileChooser();
            fc.showSaveDialog(gui);
            File file = fc.getSelectedFile();
            // Read
            if (file != null) {
                String texts = gui.getTextDisplay().getText();
                try (FileWriter fw = new FileWriter(file)) {
                    for (int i = 0; i < texts.length(); i++) {
                        fw.write(texts.charAt(i));
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        } else if (command.equals("Close")) {
            System.exit(0);
        }
    }

}
