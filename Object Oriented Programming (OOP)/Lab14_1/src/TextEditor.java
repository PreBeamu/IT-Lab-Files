
import java.awt.*;
import javax.swing.*;

public class TextEditor extends JFrame {

    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem m_new, m_open, m_save, m_close;
    private JTextArea textDisplay;
    private ActionHandler handler;

    public TextEditor() {
        handler = new ActionHandler(this);
        this.setLayout(new BorderLayout());
        
        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        
        m_new = new JMenuItem("New");
        m_new.addActionListener(handler);
        m_open = new JMenuItem("Open");
        m_open.addActionListener(handler);
        m_save = new JMenuItem("Save");
        m_save.addActionListener(handler);
        m_close = new JMenuItem("Close");
        m_close.addActionListener(handler);
        
        this.setJMenuBar(menuBar);
        menuBar.add(fileMenu);
        fileMenu.add(m_new);
        fileMenu.add(m_open);
        fileMenu.add(m_save);
        fileMenu.addSeparator();
        fileMenu.add(m_close);
       
        textDisplay = new JTextArea();
        this.add(textDisplay,BorderLayout.CENTER);

        this.setTitle("Text Editor");
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public JTextArea getTextDisplay() {
        return textDisplay;
    }

}
