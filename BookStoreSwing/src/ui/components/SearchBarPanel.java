package ui.components;

import config.Appconfig;
import javax.swing.*;

import java.awt.*;

public class SearchBarPanel extends JPanel {
  private static final long serialVersionUID = 1L;
    private JTextField searchField;
    private JButton searchButton;
    
    public SearchBarPanel() {
        initializePanel();
        setupComponents();
        setupLayout();
    }
    
    private void initializePanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(400, 40));
    }
    
    private void setupComponents() {
        // Search field
        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(300, 35));
        searchField.setFont(Appconfig.NORMAL_FONT);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Appconfig.BORDER_COLOR),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        searchField.setText("Search books, authors and categories...");
        
        // Search button
        searchButton = new JButton("🔍");
        searchButton.setPreferredSize(new Dimension(40, 35));
        searchButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        searchButton.setBackground(Appconfig.SECONDARY_COLOR);
        searchButton.setForeground(Color.WHITE);
        searchButton.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        searchButton.setFocusPainted(false);
        searchButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        add(searchField, BorderLayout.CENTER);
        add(searchButton, BorderLayout.EAST);
    }
    
    public String getSearchText() {
        return searchField.getText();
    }
    
    public void setSearchText(String text) {
        searchField.setText(text);
    }
}