package utils;

import java.awt.Component;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

public class TableUtils {
    public static JLabel createTitle(String title) {

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleLabel.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        return titleLabel;
    }
}
