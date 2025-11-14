package ui.pages;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class HomePagePanel extends JPanel {

    public HomePagePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);

        JPanel heroContainer = new JPanel();
        heroContainer.setLayout(new BoxLayout(heroContainer, BoxLayout.X_AXIS));
        heroContainer.setOpaque(false);
        heroContainer.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel welcome = new JLabel("<html><div style='width:500px; font-family:Serif; font-size:16pt;'>"
                + "“Welcome to Libris”<br><br>"
                + "“Welcome to libiris\r\n"
                + "It’s a pleasure to have you here. Whether you’re searching for timeless classics, modern bestsellers, or something completely new, I’m here to guide you. Feel free to explore our categories, and if you need help choosing the right book, don’t hesitate to reach out — I’d be glad to assist you.\r\n"
                + "Enjoy your visit and happy reading!”"
                + "</div></html>");
        welcome.setBorder(new EmptyBorder(30, 20, 30, 20));
        heroContainer.add(welcome);

        heroContainer.add(Box.createRigidArea(new Dimension(20, 0)));

        JLabel rightHeroImage = new JLabel();
        rightHeroImage.setPreferredSize(new Dimension(502, 752));
        loadHeroImage(rightHeroImage, "/images/heror.jpg");
        heroContainer.add(rightHeroImage);

        contentPanel.add(heroContainer);

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadHeroImage(JLabel target, String resourcePath) {
        URL u = getClass().getResource(resourcePath);
        if (u != null) {
            try {
                BufferedImage src = ImageIO.read(u);
                Image scaled = src.getScaledInstance(
                        target.getPreferredSize().width,
                        target.getPreferredSize().height,
                        Image.SCALE_SMOOTH);
                target.setIcon(new ImageIcon(scaled));
            } catch (IOException e) {
                System.out.println("Error loading hero image: " + resourcePath);
            }
        } else {
            System.out.println("Hero image not found: " + resourcePath);
        }
    }
}
