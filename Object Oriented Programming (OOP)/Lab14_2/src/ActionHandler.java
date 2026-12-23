
import java.awt.event.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class ActionHandler implements ActionListener, WindowListener {

    private BookView gui;

    public ActionHandler(BookView ui) {
        this.gui = ui;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        int currentIndex = gui.getCurrentIndex();

        String nameField = gui.getName_f().getText();
        double priceField = 0;
        String typeField = (String) gui.getType_f().getSelectedItem();

        if (!gui.getPrice_f().getText().equals("")) {
            priceField = Double.parseDouble(gui.getPrice_f().getText());
        }

        if (command.equals("Add")) {
            new BookAdd(gui);
        } else if (command.equals("Update")) {
            if (gui.getAllBooks().size() > 0) {
                Book book = gui.getAllBooks().get(currentIndex);
                book.setName(nameField);
                book.setPrice(priceField);
                book.setType(typeField);
                gui.loadBooksData(gui.getAllBooks(), currentIndex);
                JOptionPane.showMessageDialog(null, "Done it.", "Update Command", JOptionPane.PLAIN_MESSAGE);
            }
        } else if (command.equals("Delete")) {
            if (gui.getAllBooks().size() > 0) {
                gui.getAllBooks().remove(currentIndex);
                if (currentIndex > 0) {
                    gui.loadBooksData(gui.getAllBooks(), currentIndex - 1);
                } else {
                    gui.getName_f().setText("");
                    gui.getPrice_f().setText("");
                    gui.getType_f().setSelectedItem("General");
                }
                JOptionPane.showMessageDialog(null, "Done it.", "Delete Command", JOptionPane.PLAIN_MESSAGE);
            }
        } else if (command.equals(">>>")) {
            if (currentIndex + 1 < gui.getAllBooks().size()) {
                gui.loadBooksData(gui.getAllBooks(), currentIndex + 1);
            }
        } else if (command.equals("<<<")) {
            if (currentIndex - 1 >= 0) {
                gui.loadBooksData(gui.getAllBooks(), currentIndex - 1);
            }
        }
    }

    @Override
    public void windowClosing(WindowEvent e) {
        try (FileOutputStream fOut = new FileOutputStream("Book.data"); ObjectOutputStream oout = new ObjectOutputStream(fOut)) {
            oout.writeObject(gui.getAllBooks());
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void windowOpened(WindowEvent e) {
        File file = new File("Book.data");
        if (file.exists()) {
            try (FileInputStream fin = new FileInputStream(file); ObjectInputStream in = new ObjectInputStream(fin)) {
                ArrayList<Book> bookArray = (ArrayList<Book>) in.readObject();
                gui.loadBooksData(bookArray, 0);
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void windowClosed(WindowEvent e) {
    }

    @Override
    public void windowIconified(WindowEvent e) {
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
    }

    @Override
    public void windowActivated(WindowEvent e) {
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
    }

}
