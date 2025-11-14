package ui.pages;

import javax.swing.*;
import java.awt.*;
import config.Appconfig;

public class AccountPagePanel extends JPanel {
    public AccountPagePanel() {
        setBackground(Appconfig.BACKGROUND_COLOR);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Account");
        title.setFont(Appconfig.HEADER_FONT);
        title.setForeground(Appconfig.PRIMARY_COLOR);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        JTextArea infoArea = new JTextArea("Account info goes here...");
        infoArea.setFont(Appconfig.NORMAL_FONT);
        infoArea.setEditable(false);
        add(infoArea, BorderLayout.CENTER);
    }
}
