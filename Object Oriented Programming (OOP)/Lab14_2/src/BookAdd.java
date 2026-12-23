
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class BookAdd extends JFrame {

    private JPanel top, bottom, pa1, pa2, pa3;
    private JLabel name_l, price_l, type_l;
    private JTextField name_f, price_f;
    private JComboBox type_f;
    private JButton insert;

    public BookAdd(BookView bookViewer) {
        this.setLayout(new BorderLayout());

        top = new JPanel();
        top.setLayout(new GridLayout(3, 1));

        pa1 = new JPanel();
        pa1.setLayout(new GridLayout(1, 2));
        pa2 = new JPanel();
        pa2.setLayout(new GridLayout(1, 2));
        pa3 = new JPanel();
        pa3.setLayout(new GridLayout(1, 2));

        name_l = new JLabel("   Name");
        name_f = new JTextField();
        pa1.add(name_l);
        pa1.add(name_f);

        price_l = new JLabel("   Price");
        price_f = new JTextField();
        pa2.add(price_l);
        pa2.add(price_f);

        type_l = new JLabel("   Type");
        type_f = new JComboBox();
        type_f.addItem("General");
        type_f.addItem("Computer");
        type_f.addItem("Math&Sci");
        type_f.addItem("Photo");
        pa3.add(type_l);
        pa3.add(type_f);

        top.add(pa1);
        top.add(pa2);
        top.add(pa3);

        bottom = new JPanel();
        insert = new JButton("Insert");
        insert.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!name_f.getText().equals("") && !price_f.getText().equals("")) {
                    Book newBook = new Book();
                    newBook.setName(name_f.getText());
                    newBook.setPrice(Double.parseDouble(price_f.getText()));
                    newBook.setType((String) type_f.getSelectedItem());
                    bookViewer.getAllBooks().add(newBook);
                    BookAdd.this.dispose();
                    bookViewer.loadBooksData(bookViewer.getAllBooks(), bookViewer.getAllBooks().size()-1);
                    JOptionPane.showMessageDialog(null, "Done it.", null, JOptionPane.PLAIN_MESSAGE);
                }
            }
        });

        bottom.add(insert);

        this.add(top, BorderLayout.CENTER);
        this.add(bottom, BorderLayout.SOUTH);
        this.pack();
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.setVisible(true);
    }
}
