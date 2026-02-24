package components.app;

import javax.swing.*;
import java.awt.*;

public class LabelTextField extends JPanel {

    private JLabel label;
    private JTextField textField;

    public LabelTextField(String labelText, int fieldSize) {

        setLayout(new BorderLayout(5,5));

        label = new JLabel(labelText);
        textField = new JTextField(fieldSize);

        add(label, BorderLayout.NORTH);
        add(textField, BorderLayout.CENTER);
    }

    public String getText() {
        return textField.getText();
    }

    public void setText(String text) {
        textField.setText(text);
    }

    public JTextField getTextField() {
        return textField;
    }

    public JLabel getLabel() {
        return label;
    }
}
