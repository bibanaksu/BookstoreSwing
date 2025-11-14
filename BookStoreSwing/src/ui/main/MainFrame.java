package ui.main;

import ui.components.FooterPanel;
import ui.components.HeaderPanel;
import ui.components.NavigationPanel;
import ui.pages.BookPagePanel;
import ui.pages.HomePagePanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private CardLayout cardLayout;
    private JPanel mainPanel;
    private HomePagePanel homePage;
    private BookPagePanel bookPage;
    public NavigationPanel navBar;

    public MainFrame() {
        setTitle("Libris - Bookstore");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 820);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // ---------- HEADER + NAVIGATION CONTAINER ----------
        JPanel topContainer = new JPanel(new BorderLayout());

        HeaderPanel header = new HeaderPanel();
        navBar = new NavigationPanel(this);

        topContainer.add(header, BorderLayout.NORTH);
        topContainer.add(navBar, BorderLayout.SOUTH);

        add(topContainer, BorderLayout.NORTH); // top container contains both

        // ---------- MAIN PANEL ----------
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        homePage = new HomePagePanel();
        bookPage = new BookPagePanel();

        mainPanel.add(homePage, "home");
        mainPanel.add(bookPage, "books");

        add(mainPanel, BorderLayout.CENTER);

        // ---------- FOOTER ----------
        FooterPanel footer = new FooterPanel();
        add(footer, BorderLayout.SOUTH);

        // Show home page initially
        cardLayout.show(mainPanel, "home");

        setVisible(true);
    }

    public void showHomePage() {
        cardLayout.show(mainPanel, "home");
    }

    public void showBooksPage() {
        cardLayout.show(mainPanel, "books");
    }
}
