package it.unibo.mvc;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

/**
 * This class is a simple application that writes a random number on a file.
 *
 * <p>x\
 * This application does not exploit the model-view-controller pattern, and as
 * such is just to be used to learn the basics, not as a template for your
 * applications.
 */
public class MiniGUI {

    private static final String TITLE = "A very simple GUI application";
    private static final int PROPORTION = 5; 
    private final Random randomGenerator = new Random();
    private final JFrame frame = new JFrame(TITLE); // tipo la window in wpf

    /**
     * Creates a new {@link MiniGUI}.
     */
    public MiniGUI() {

        final JPanel canvas = new JPanel(); //tipo la gridbox 
        canvas.setLayout(new BorderLayout());
        final JButton write = new JButton("Print a random number on standard output");
        canvas.add(write, BorderLayout.CENTER);
        frame.setContentPane(canvas);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //### Part 1
        // 1. Create a new `JPanel`
        // 2. Use an horizontal `BoxLayout` as layout
        // 3. Set the new `JPanel` as the only content of the center of the previously existing BorderLayout`
        // 4. Add the `JButton` to the new panel
        // 5. Test your application: it should appear similar, but the button will get smaller
        // 6. In `display()`, use `JFrame.pack()` to resize the frame to the minimum size prior to displaying
        final JPanel canvas2 = new JPanel();
        canvas2.setLayout(new BoxLayout(canvas2, BoxLayout.X_AXIS));
        canvas.add(canvas2, BorderLayout.CENTER);
        canvas2.add(write, BorderLayout.CENTER);
        // ### Part 2
        // 1. Create a new text field labeled "Result"
        // 2. Add it to the external `JPanel` in such a way that it gets on the top of the frame (`Borderlayout.NORTH`)
        // 3. Test your application. Verify that you can see a new Text field, but it is useless
        final JLabel result = new JLabel("Result"); 
        canvas.add(result, BorderLayout.NORTH);
        // ### Part 3
        // 1. Modify the application in such a way that the text field displays the same number that gets printed
        // 2. Test it
        /*
         * Handlers
         */
        write.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent e) {
                final double randomNumber = randomGenerator.nextDouble();
                IO.println(randomNumber);
                result.setText(String.valueOf(randomNumber));
            }
        });
    }

    private void display() {
        /*
         * Make the frame one fifth the resolution of the screen. This very
         * method is enough for a single screen setup. In case of multiple
         * monitors, the primary is selected. In order to deal coherently with
         * multimonitor setups, other facilities exist (see the Java
         * documentation about this issue). It is MUCH better than manually
         * specify the size of a window in pixel: it takes into account the
         * current resolution.
         */
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        frame.setSize(sw / PROPORTION, sh / PROPORTION);
        /*
         * Instead of appearing at (0,0), upper left corner of the screen, this
         * flag makes the OS window manager take care of the default positioning
         * on screen. Results may vary, but it is generally the best choice.
         */
        frame.setLocationByPlatform(true);
        /*
         * Resize the frame to minimum size
         */
        frame.pack(); // ti riduce la finestra al minimo, eliminando gli spazi vuoti.
        /*
         * OK, ready to pull the frame onscreen
         */
        frame.setVisible(true);
    }

    /**
     * Launches the application.
     */
    public static void main() {
        new MiniGUI().display();
    }

}
