
import java.time.*;
import java.time.format.*;
import javax.swing.*;

public class Update implements Runnable {

    private ClockGUI gui;

    public Update(ClockGUI gui) {
        this.gui = gui;
    }

    @Override
    public void run() {
        while (true) {
            try {
                DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
                DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
                LocalDateTime now = LocalDateTime.now();
                String date = now.format(dateFormatter);
                String time = now.format(timeFormatter);

                gui.getDate_l().setText(date);
                gui.getTime_l().setText(time);

                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

}
