package ui.pages;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BookPagePanel extends JPanel {

    public BookPagePanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 240, 234));

        // Title
        JLabel title = new JLabel("All Books", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 28));
        title.setBorder(new EmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        // Books Grid
        JPanel grid = new JPanel(new GridLayout(4, 4, 20, 20));
        grid.setBorder(new EmptyBorder(20, 20, 20, 20));
        grid.setOpaque(false);

        // 16 books
        for (int i = 1; i <= 16; i++) {
            grid.add(createBookCard(
                    "Book Title " + i,
                    "Author " + i,
                    "$" + (10 + i),
                    "/images/book" + i + ".jpg"
            ));
        }

        JScrollPane scrollPane = new JScrollPane(grid);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    // ---------- Book Card ----------
    private JPanel createBookCard(String title, String author, String price, String imgPath) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setBackground(Color.WHITE);

        // Image
        JLabel imgLabel = new JLabel();
        imgLabel.setPreferredSize(new Dimension(150, 220));
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(imgPath));
            Image scaled = icon.getImage().getScaledInstance(150, 220, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(scaled));
        } catch (Exception e) {
            imgLabel.setText("No Image");
        }

        JLabel t = new JLabel(title);
        t.setFont(new Font("Serif", Font.BOLD, 16));

        JLabel a = new JLabel(author);
        a.setFont(new Font("Serif", Font.PLAIN, 14));
        a.setForeground(Color.GRAY);

        JLabel p = new JLabel(price);
        p.setFont(new Font("Serif", Font.BOLD, 16));
        p.setForeground(new Color(120, 80, 40));

        JButton addBtn = new JButton("Add to Cart");
        addBtn.setBackground(new Color(140, 110, 60));
        addBtn.setForeground(Color.WHITE);

        card.add(imgLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(t);
        card.add(a);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(p);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(addBtn);

        return card;
    }
}
