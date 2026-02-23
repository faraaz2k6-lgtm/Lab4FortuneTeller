import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame {

    private JTextArea outputArea;        // area
    private Random rand = new Random();  // rng
    private int lastIndex = -1;          // last

    private String[] fortunes = {        // list
            "A surprise quiz is coming, but you will survive.",
            "You will find the bug right after you stop looking.",
            "Your code will work on the first run. Screenshot it.",
            "Someone will say nice GUI and you will smile.",
            "Coffee will increase your debugging power today.",
            "You will learn one shortcut that saves your life.",
            "A mysterious error will disappear after restarting.",
            "Your future contains fewer semicolons.",
            "You will finally understand Swing layouts.",
            "A group project will go better than expected.",
            "Your next Git commit will be perfect.",
            "Luck is on your side today."
    };

    public FortuneTellerFrame() {

        setTitle("Fortune Teller");                     // title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// close
        setLayout(new BorderLayout());                  // layout

        add(createTopPanel(), BorderLayout.NORTH);      // top
        add(createMiddlePanel(), BorderLayout.CENTER);  // mid
        add(createBottomPanel(), BorderLayout.SOUTH);   // bot

        sizeAndCenterFrame();                           // size
        setVisible(true);                               // show
    }

    private JPanel createTopPanel() {

        JPanel panel = new JPanel();                    // panel

        // load image
        ImageIcon original = new ImageIcon("images/fortune.png");

        // scale image so it does not break layout
        Image scaled = original.getImage()
                .getScaledInstance(300, 300, Image.SCALE_SMOOTH);

        ImageIcon icon = new ImageIcon(scaled);         // icon

        JLabel label = new JLabel("Fortune Teller", icon, JLabel.CENTER);

        label.setHorizontalTextPosition(JLabel.CENTER); // pos
        label.setVerticalTextPosition(JLabel.BOTTOM);   // pos
        label.setFont(new Font("Serif", Font.BOLD, 48));// font

        panel.add(label);                               // add
        return panel;                                  // return
    }

    private JScrollPane createMiddlePanel() {

        outputArea = new JTextArea();                   // area
        outputArea.setEditable(false);                  // lock
        outputArea.setFont(new Font("SansSerif", Font.PLAIN, 18)); // font

        return new JScrollPane(outputArea);             // scroll
    }

    private JPanel createBottomPanel() {

        JPanel panel = new JPanel();                    // panel

        JButton readButton = new JButton("Read My Fortune!"); // read
        JButton quitButton = new JButton("Quit");             // quit

        Font font = new Font("SansSerif", Font.BOLD, 16);     // font
        readButton.setFont(font);                      // apply
        quitButton.setFont(font);                      // apply

        readButton.addActionListener(e -> showRandomFortune()); // click
        quitButton.addActionListener(e -> System.exit(0));      // exit

        panel.add(readButton);                         // add
        panel.add(quitButton);                         // add

        return panel;                                  // return
    }

    private void showRandomFortune() {

        int index;                                     // index

        do {
            index = rand.nextInt(fortunes.length);     // pick
        } while (index == lastIndex);                  // avoid

        lastIndex = index;                             // save
        outputArea.append(fortunes[index] + "\n");     // add
        outputArea.setCaretPosition(
                outputArea.getDocument().getLength()); // scroll
    }

    private void sizeAndCenterFrame() {

        Toolkit tk = Toolkit.getDefaultToolkit();      // tk
        Dimension screen = tk.getScreenSize();         // scr

        int w = (int) (screen.width * 0.75);           // w
        int h = (int) (screen.height * 0.75);          // h

        setSize(w, h);                                 // size
        setLocationRelativeTo(null);                   // center
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FortuneTellerFrame()); // main
    }
}
