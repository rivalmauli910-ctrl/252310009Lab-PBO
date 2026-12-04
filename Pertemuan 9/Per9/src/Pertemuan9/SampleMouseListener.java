package Pertemuan9;

import java.awt.EventQueue;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.event.MouseInputListener;
import javax.swing.ImageIcon;

public class SampleMouseListener extends JFrame implements MouseInputListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private JLabel lblImage;

    ImageIcon smile, angry, cry, surprised;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    SampleMouseListener frame = new SampleMouseListener();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public SampleMouseListener() {
        setTitle("Contoh Mouse Listener");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 500);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        initialize();
    }

    private void initialize() {

        lblImage = new JLabel();
        lblImage.setBounds(100, 100, 250, 250);
        contentPane.add(lblImage);

        // Memberikan MouseListener
        lblImage.addMouseListener(this);
        lblImage.addMouseMotionListener(this);

        String packageName = "Pertemuan9/Gambar/";

        smile = new ImageIcon(
            getClass().getClassLoader().getResource(packageName + "smile.jpg"));

        surprised = new ImageIcon(
            getClass().getClassLoader().getResource(packageName + "surprised.jpg"));

        cry = new ImageIcon(
            getClass().getClassLoader().getResource(packageName + "cry.jpg"));

        angry = new ImageIcon(
            getClass().getClassLoader().getResource(packageName + "angry.jpg"));

        lblImage.setIcon(smile);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("You just clicked");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("You just pressed");
        lblImage.setIcon(angry);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("You just released");
        lblImage.setIcon(cry);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("You just entered the frame");
        lblImage.setIcon(surprised);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("You just exit the frame");
        lblImage.setIcon(smile);
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        System.out.println("You just dragged the mouse");
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        System.out.println("You just moved the mouse");
    }
}