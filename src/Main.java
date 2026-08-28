import ai.GroqClient;
import ui.MainFrame;
import ui.PersonaGeneratorController;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String apiKey = System.getenv("GROQ_API_KEY");

        SwingUtilities.invokeLater(() -> {
            try {
                GroqClient groqClient = new GroqClient(apiKey);
                PersonaGeneratorController controller = new PersonaGeneratorController(groqClient);
                new MainFrame(controller).setVisible(true);
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(),
                        "Configuration error", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}
