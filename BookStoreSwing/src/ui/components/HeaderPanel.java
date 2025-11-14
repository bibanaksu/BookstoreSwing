package ui.components;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class HeaderPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    public final JTextField searchField;
    public final JButton searchBtn;
    public final JButton homeBtn;
    public final JButton cartBtn;
    public final JButton accountBtn;
    private final JLabel logoLabel;

    public HeaderPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(250, 245, 240));
        setBorder(new EmptyBorder(8, 18, 8, 18));

        // ---------- LEFT: LOGO ----------
        logoLabel = new JLabel();
        logoLabel.setPreferredSize(new Dimension(200, 60));
        loadLogo("/resources/logo.png");
        add(logoLabel, BorderLayout.WEST);

        // ---------- CENTER: SEARCH ----------
        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);

        JPanel searchBox = new JPanel(new BorderLayout(8, 0));
        searchBox.setBackground(new Color(255, 255, 250));
        searchBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 155, 90), 2, true),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        searchBox.setPreferredSize(new Dimension(520, 44));

        searchField = new JTextField("Search a Book");
        searchField.setFont(new Font("Serif", Font.PLAIN, 16));
        searchField.setBorder(null);
        // placeholder behavior
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if ("Search a Book".equals(searchField.getText())) searchField.setText("");
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().trim().isEmpty()) searchField.setText("Search a Book");
            }
        });

        searchBtn = new JButton("Search");
        searchBtn.setFont(new Font("Serif", Font.BOLD, 14));
        searchBtn.setBackground(new Color(85, 60, 30));
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);

        searchBox.add(searchField, BorderLayout.CENTER);
        searchBox.add(searchBtn, BorderLayout.EAST);

        center.add(searchBox);
        add(center, BorderLayout.CENTER);

        // ---------- RIGHT: ICON BUTTONS ----------
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 0));
        right.setOpaque(false);

        homeBtn = createIconButton("/images/home.png", "Home");
        cartBtn = createIconButton("/images/shopping_cart_24dp_1F1F1F_FILL0_wght400_GRAD0_opsz24.png", "Cart");
        accountBtn = createIconButton("/images/account.png", "Account");

        right.add(homeBtn);
        right.add(cartBtn);
        right.add(accountBtn);

        add(right, BorderLayout.EAST);
    }

    private void loadLogo(String resourcePath) {
        try {
            URL url = getClass().getResource(resourcePath);
            if (url != null) {
                BufferedImage src = ImageIO.read(url);
                Image scaled = src.getScaledInstance(160, 50, Image.SCALE_SMOOTH);
                logoLabel.setIcon(new ImageIcon(scaled));
            } else {
                logoLabel.setText("LIBRIS");
                logoLabel.setFont(new Font("Serif", Font.BOLD, 28));
            }
        } catch (IOException ex) {
            logoLabel.setText("LIBRIS");
            logoLabel.setFont(new Font("Serif", Font.BOLD, 28));
        }
    }

    private JButton createIconButton(String iconResource, String text) {
        JButton b = new JButton();
        b.setLayout(new BorderLayout(4, 0));
        b.setOpaque(false);
        b.setContentAreaFilled(false);
        b.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // load icon
        JLabel iconLabel = new JLabel();
        URL u = getClass().getResource(iconResource);
        if (u != null) {
            try {
                BufferedImage img = ImageIO.read(u);
                Image s = img.getScaledInstance(28, 28, Image.SCALE_SMOOTH);
                iconLabel.setIcon(new ImageIcon(s));
            } catch (IOException e) {
                // ignore
            }
        }
        JLabel txt = new JLabel(text);
        txt.setFont(new Font("Serif", Font.PLAIN, 14));
        txt.setHorizontalAlignment(SwingConstants.CENTER);

        b.add(iconLabel, BorderLayout.WEST);
        b.add(txt, BorderLayout.CENTER);
        return b;
    }
}
