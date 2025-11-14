package ui.pages;

import javax.swing.*;
import java.awt.*;
import config.Appconfig;

public class CartPagePanel extends JPanel {

    public CartPagePanel() {
        setBackground(Appconfig.BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Your Cart");
        title.setFont(Appconfig.HEADER_FONT);
        title.setForeground(Appconfig.PRIMARY_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        JTextArea itemsArea = new JTextArea("Your cart is empty...");
        itemsArea.setFont(Appconfig.NORMAL_FONT);
        itemsArea.setEditable(false);
        add(itemsArea, BorderLayout.CENTER);
    }
}
