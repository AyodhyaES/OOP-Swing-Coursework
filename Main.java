import controller.BurgerShopController;
import view.HomeFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Launch on EDT
        SwingUtilities.invokeLater(() -> {
            BurgerShopController controller = new BurgerShopController();
            HomeFrame homeFrame = new HomeFrame(controller);
            homeFrame.setVisible(true);
        });
    }
}