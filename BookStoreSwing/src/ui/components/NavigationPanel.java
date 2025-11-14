package ui.components;

import ui.pages.BookPagePanel;
import ui.pages.HomePagePanel;

import javax.swing.*;
import java.awt.*;

public class NavigationPanel extends JPanel {

    private JButton shopAllBooksBtn;
    private JButton romanceBtn;
    private JButton historicalBtn;
    private JButton mysteryBtn;
    private JButton technologyBtn;
    private JButton classicBtn;

    public NavigationPanel(JFrame parentFrame) {

        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 15));
        setBackground(new Color(245, 240, 230)); // #F5F0EA

        shopAllBooksBtn = createButton("Shop All Books");
        romanceBtn = createButton("Romance");
        historicalBtn = createButton("Historical");
        mysteryBtn = createButton("Mystery");
        technologyBtn = createButton("Technology");
        classicBtn = createButton("Classic Literature");

        add(shopAllBooksBtn);
        add(romanceBtn);
        add(historicalBtn);
        add(mysteryBtn);
        add(technologyBtn);
        add(classicBtn);

        shopAllBooksBtn.addActionListener(e -> switchToBooksPage(parentFrame));
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Serif", Font.BOLD, 16));
        btn.setBackground(new Color(140, 110, 60));
        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void switchToBooksPage(JFrame parentFrame) {
        parentFrame.getContentPane().removeAll();

        // ---------- TOP CONTAINER (Header + Categories) ----------
        JPanel topContainer = new JPanel(new BorderLayout());
        topContainer.add(new HeaderPanel(), BorderLayout.NORTH);
        topContainer.add(this, BorderLayout.SOUTH);

        parentFrame.add(topContainer, BorderLayout.NORTH);

        // ---------- BOOKS PAGE ----------
        BookPagePanel booksPage = new BookPagePanel();
        parentFrame.add(booksPage, BorderLayout.CENTER);

        parentFrame.revalidate();
        parentFrame.repaint();
    }
}
