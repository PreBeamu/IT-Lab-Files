
import java.awt.*;
import java.util.*;
import javax.swing.*;

public class BookView extends JFrame {

    private JPanel top, bottom, pa1, pa2, pa3, bt1, bt2;
    private JLabel name_l, price_l, type_l;
    private JTextField name_f, price_f, bookNum;
    private JButton next, prev, add, upd, del;
    private JComboBox type_f;
    private int currentIndex = 0;
    private ArrayList<Book> allBooks = new ArrayList<>();

    public BookView() {
        ActionHandler handler = new ActionHandler(this);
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
        bottom.setLayout(new GridLayout(2, 1));

        bt1 = new JPanel();
        bt1.setLayout(new FlowLayout());
        bookNum = new JTextField("0", 4);
        next = new JButton(">>>");
        next.addActionListener(handler);
        prev = new JButton("<<<");
        prev.addActionListener(handler);
        bt1.add(prev);
        bt1.add(bookNum);
        bt1.add(next);

        bt2 = new JPanel();
        bt2.setLayout(new FlowLayout());
        add = new JButton("Add");
        add.addActionListener(handler);
        upd = new JButton("Update");
        upd.addActionListener(handler);
        del = new JButton("Delete");
        del.addActionListener(handler);
        bt2.add(add);
        bt2.add(upd);
        bt2.add(del);

        bottom.add(bt1);
        bottom.add(bt2);

        this.add(top, BorderLayout.CENTER);
        this.add(bottom, BorderLayout.SOUTH);
        this.setSize(250, 225);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setVisible(true);
        this.addWindowListener(handler);
    }

    public JTextField getBookNum() {
        return bookNum;
    }

    public JTextField getName_f() {
        return name_f;
    }

    public JTextField getPrice_f() {
        return price_f;
    }

    public JComboBox getType_f() {
        return type_f;
    }
    
    public ArrayList<Book> getAllBooks() {
        return allBooks;
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public void loadBooksData(ArrayList<Book> booksData, int index) {
        this.allBooks = booksData;
        name_f.setText(allBooks.get(index).getName());
        price_f.setText(allBooks.get(index).getPrice() + "");
        type_f.setSelectedItem(allBooks.get(index).getType());
        bookNum.setText(index+"");
        currentIndex = index;
    }

}
