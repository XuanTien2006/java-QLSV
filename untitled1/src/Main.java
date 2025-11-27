import view.LoginForm;
import util.UITheme;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UITheme.installNimbus();
            new LoginForm();
        });
    }
}