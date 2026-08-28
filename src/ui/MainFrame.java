package ui;

import persona.factory.ForeignTouristFactory;
import persona.factory.PersonaFactory;
import persona.factory.RuralOlderAdultFactory;
import persona.factory.UrbanYoungAdultFactory;
import persona.factory.VisuallyImpairedFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Swing interface for a UX tester: pick a persona segment, name the
 * app/feature under test, and get a full synthetic persona back.
 * Visual language: soft lavender background, a purple-blue gradient
 * header, floating cards with a subtle drop shadow, and a colored
 * avatar with initials per segment.
 */
public class MainFrame extends JFrame {

    // --- Palette -----------------------------------------------------
    private static final Color BG = new Color(0xEEF1F8);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color HEADER_START = new Color(0x6C63FF);
    private static final Color HEADER_END = new Color(0x4A56E2);
    private static final Color ACCENT = new Color(0x6C63FF);
    private static final Color ACCENT_HOVER = new Color(0x5A52E0);
    private static final Color TEXT_PRIMARY = new Color(0x1E2230);
    private static final Color TEXT_SECONDARY = new Color(0x7A7F92);
    private static final Color BORDER = new Color(0xE3E6F0);

    private static final Color[] SEGMENT_COLORS = {
            new Color(0xFF8A65), new Color(0x26C6DA), new Color(0x7E57C2), new Color(0xFFB300)
    };
    private static final Color[] CARD_ACCENTS = {
            new Color(0x6C63FF), new Color(0x00BFA5), new Color(0xFF6B6B)
    };

    private final Map<String, PersonaFactory> factories = new LinkedHashMap<>();
    private JComboBox<String> segmentSelector;
    private JTextField appNameField;
    private JButton generateButton;
    private JLabel statusLabel;
    private AvatarPanel avatar;
    private JLabel segmentTitle;
    private JLabel segmentSubtitle;

    private JTextArea profileArea;
    private JTextArea navigationArea;
    private JTextArea feedbackArea;

    private final PersonaGeneratorController controller;

    public MainFrame(PersonaGeneratorController controller) {
        super("Synthetic Persona Generator - UX Testing");
        this.controller = controller;

        factories.put("Rural Older Adult", new RuralOlderAdultFactory());
        factories.put("Visually Impaired User", new VisuallyImpairedFactory());
        factories.put("Urban Young Adult", new UrbanYoungAdultFactory());
        factories.put("Foreign Tourist", new ForeignTouristFactory());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(900, 620));
        setSize(1100, 700);
        setLocationRelativeTo(null);

        add(buildHeader(), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(22, 22));
        body.setBackground(BG);
        body.setBorder(new EmptyBorder(20, 22, 22, 22));

        body.add(buildSidebar(), BorderLayout.WEST);

        JPanel resultColumn = new JPanel();
        resultColumn.setBackground(BG);
        resultColumn.setLayout(new BoxLayout(resultColumn, BoxLayout.Y_AXIS));

        resultColumn.add(buildIdentityHeader());
        resultColumn.add(Box.createVerticalStrut(18));

        profileArea = buildResultArea();
        navigationArea = buildResultArea();
        feedbackArea = buildResultArea();

        resultColumn.add(buildCard("Persona profile", "\uD83D\uDC64", profileArea, CARD_ACCENTS[0]));
        resultColumn.add(Box.createVerticalStrut(16));
        resultColumn.add(buildCard("Navigation pattern", "\uD83E\uDDED", navigationArea, CARD_ACCENTS[1]));
        resultColumn.add(Box.createVerticalStrut(16));
        resultColumn.add(buildCard("User feedback", "\uD83D\uDCAC", feedbackArea, CARD_ACCENTS[2]));

        JScrollPane scroll = new JScrollPane(resultColumn);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(14);
        scroll.setBackground(BG);
        scroll.getViewport().setBackground(BG);

        body.add(scroll, BorderLayout.CENTER);
        add(body, BorderLayout.CENTER);

        generateButton.addActionListener(e -> onGenerate());
    }

    private JPanel buildHeader() {
        GradientPanel header = new GradientPanel(HEADER_START, HEADER_END);
        header.setLayout(new BorderLayout());
        header.setPreferredSize(new Dimension(0, 72));

        JPanel inner = new JPanel();
        inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
        inner.setOpaque(false);
        inner.setBorder(new EmptyBorder(12, 26, 12, 26));

        JLabel title = new JLabel("Synthetic Persona Generator");
        title.setFont(new Font("SansSerif", Font.BOLD, 19));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("UX Testing  ·  Abstract Factory + Groq API");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        subtitle.setForeground(new Color(255, 255, 255, 210));

        inner.add(title);
        inner.add(subtitle);
        header.add(inner, BorderLayout.WEST);
        return header;
    }

    private JPanel buildSidebar() {
        ShadowRoundedPanel panel = new ShadowRoundedPanel(18, CARD_BG);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(24, 20, 24, 20));
        panel.setPreferredSize(new Dimension(270, 0));
        panel.setMaximumSize(new Dimension(270, Integer.MAX_VALUE));

        panel.add(sectionLabel("1. PERSONA SEGMENT", CARD_ACCENTS[0]));
        panel.add(Box.createVerticalStrut(8));

        segmentSelector = new JComboBox<>(factories.keySet().toArray(new String[0]));
        styleComboBox(segmentSelector);
        panel.add(segmentSelector);
        panel.add(Box.createVerticalStrut(24));

        panel.add(sectionLabel("2. APP / FEATURE TO EVALUATE", CARD_ACCENTS[1]));
        panel.add(Box.createVerticalStrut(8));

        appNameField = new JTextField("Mobile banking transfer flow");
        styleTextField(appNameField);
        panel.add(appNameField);
        panel.add(Box.createVerticalStrut(28));

        generateButton = new RoundedButton("Generate persona", ACCENT, ACCENT_HOVER);
        generateButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        generateButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        panel.add(generateButton);
        panel.add(Box.createVerticalStrut(12));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(TEXT_SECONDARY);
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(statusLabel);

        panel.add(Box.createVerticalGlue());

        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER);
        sep.setAlignmentX(Component.LEFT_ALIGNMENT);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        panel.add(sep);
        panel.add(Box.createVerticalStrut(12));

        JLabel hint = new JLabel("<html>Each segment is a family of related<br>products built by its own<br>Concrete Factory.</html>");
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        hint.setForeground(TEXT_SECONDARY);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(hint);

        return panel;
    }

    private JLabel sectionLabel(String text, Color dotColor) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        label.setForeground(dotColor.darker());
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private void styleComboBox(JComboBox<String> box) {
        box.setAlignmentX(Component.LEFT_ALIGNMENT);
        box.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        box.setFont(new Font("SansSerif", Font.PLAIN, 13));
        box.setBackground(Color.WHITE);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(2, 6, 2, 6)));
    }

    private void styleTextField(JTextField field) {
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        field.setFont(new Font("SansSerif", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(6, 10, 6, 10)));
    }

    private JPanel buildIdentityHeader() {
        ShadowRoundedPanel card = new ShadowRoundedPanel(18, CARD_BG);
        card.setLayout(new BoxLayout(card, BoxLayout.X_AXIS));
        card.setBorder(new EmptyBorder(18, 20, 18, 20));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 96));

        avatar = new AvatarPanel();
        card.add(avatar);
        card.add(Box.createHorizontalStrut(16));

        JPanel textBox = new JPanel();
        textBox.setOpaque(false);
        textBox.setLayout(new BoxLayout(textBox, BoxLayout.Y_AXIS));

        segmentTitle = new JLabel("Select a segment and generate");
        segmentTitle.setFont(new Font("SansSerif", Font.BOLD, 20));
        segmentTitle.setForeground(TEXT_PRIMARY);

        segmentSubtitle = new JLabel(" ");
        segmentSubtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        segmentSubtitle.setForeground(TEXT_SECONDARY);

        textBox.add(segmentTitle);
        textBox.add(Box.createVerticalStrut(4));
        textBox.add(segmentSubtitle);
        card.add(textBox);
        card.add(Box.createHorizontalGlue());

        return card;
    }

    private JTextArea buildResultArea() {
        JTextArea area = new JTextArea();
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setEditable(false);
        area.setOpaque(false);
        area.setFont(new Font("SansSerif", Font.PLAIN, 13));
        area.setForeground(TEXT_PRIMARY);
        area.setText("Nothing generated yet.");
        return area;
    }

    private JPanel buildCard(String title, String icon, JTextArea area, Color accent) {
        ShadowRoundedPanel card = new ShadowRoundedPanel(16, CARD_BG);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(new EmptyBorder(18, 20, 18, 20));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 190));

        JPanel titleRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        titleRow.setOpaque(false);

        JLabel badge = new JLabel(icon);
        badge.setOpaque(true);
        badge.setBackground(mix(accent, Color.WHITE, 0.82f));
        badge.setBorder(new EmptyBorder(6, 10, 6, 10));
        badge.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setBorder(new EmptyBorder(0, 10, 0, 0));

        titleRow.add(badge);
        titleRow.add(titleLabel);

        JPanel accentBar = new JPanel();
        accentBar.setBackground(accent);
        accentBar.setPreferredSize(new Dimension(4, 100));

        JPanel contentWrap = new JPanel(new BorderLayout());
        contentWrap.setOpaque(false);
        contentWrap.setBorder(new EmptyBorder(0, 0, 0, 0));
        contentWrap.add(area, BorderLayout.CENTER);

        JPanel bodyRow = new JPanel(new BorderLayout(14, 0));
        bodyRow.setOpaque(false);
        bodyRow.add(accentBar, BorderLayout.WEST);
        bodyRow.add(contentWrap, BorderLayout.CENTER);

        card.add(titleRow, BorderLayout.NORTH);
        card.add(bodyRow, BorderLayout.CENTER);

        return card;
    }

    private static Color mix(Color a, Color b, float ratio) {
        int r = (int) (a.getRed() * (1 - ratio) + b.getRed() * ratio);
        int g = (int) (a.getGreen() * (1 - ratio) + b.getGreen() * ratio);
        int bl = (int) (a.getBlue() * (1 - ratio) + b.getBlue() * ratio);
        return new Color(r, g, bl);
    }

    private void onGenerate() {
        String segment = (String) segmentSelector.getSelectedItem();
        String appName = appNameField.getText().trim();
        if (appName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an app or feature name.");
            return;
        }

        PersonaFactory factory = factories.get(segment);
        int colorIndex = Math.max(0, new ArrayList<>(factories.keySet()).indexOf(segment));
        Color segColor = SEGMENT_COLORS[colorIndex % SEGMENT_COLORS.length];

        generateButton.setEnabled(false);
        statusLabel.setText("Generating with Groq...");
        avatar.setLetters(initialsFor(segment));
        avatar.setColor(segColor);
        segmentTitle.setText(segment);
        segmentSubtitle.setText("Testing: " + appName);
        profileArea.setText("Writing profile...");
        navigationArea.setText("Writing navigation pattern...");
        feedbackArea.setText("Writing feedback...");

        SwingWorker<PersonaGeneratorController.GeneratedPersona, Void> worker = new SwingWorker<>() {
            @Override
            protected PersonaGeneratorController.GeneratedPersona doInBackground() throws Exception {
                return controller.generate(factory, appName);
            }

            @Override
            protected void done() {
                generateButton.setEnabled(true);
                try {
                    PersonaGeneratorController.GeneratedPersona persona = get();
                    profileArea.setText(
                            persona.profile.getFixedTraits() + "\n\n"
                                    + persona.profile.getBioNarrative());
                    navigationArea.setText(
                            persona.navigationPattern.getFixedBehavior() + "\n\n"
                                    + persona.navigationPattern.getNarrative());
                    feedbackArea.setText(
                            "(" + persona.feedback.getSentimentTag() + ")\n\n"
                                    + persona.feedback.getFeedbackText());
                    statusLabel.setText("Done.");
                } catch (Exception ex) {
                    statusLabel.setText("Error - see dialog.");
                    profileArea.setText("Nothing generated yet.");
                    navigationArea.setText("Nothing generated yet.");
                    feedbackArea.setText("Nothing generated yet.");
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "Could not generate persona:\n" + ex.getCause(),
                            "Groq API error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private String initialsFor(String segment) {
        String[] parts = segment.split(" ");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                sb.append(Character.toUpperCase(part.charAt(0)));
            }
            if (sb.length() >= 2) break;
        }
        return sb.toString();
    }

    /** Header panel painted with a diagonal gradient. */
    private static class GradientPanel extends JPanel {
        private final Color start;
        private final Color end;

        GradientPanel(Color start, Color end) {
            this.start = start;
            this.end = end;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp = new GradientPaint(0, 0, start, getWidth(), getHeight(), end);
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Rounded container with a soft drop shadow, used for the sidebar and cards. */
    private static class ShadowRoundedPanel extends JPanel {
        private final int radius;
        private final Color bg;

        ShadowRoundedPanel(int radius, Color bg) {
            this.radius = radius;
            this.bg = bg;
            setOpaque(false);
            setBorder(new EmptyBorder(4, 4, 8, 4));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int shadowLayers = 6;
            int x = 2, y = 3;
            int w = getWidth() - 6;
            int h = getHeight() - 10;

            for (int i = shadowLayers; i > 0; i--) {
                float alpha = 0.03f * i;
                g2.setColor(new Color(0.35f, 0.35f, 0.55f, alpha));
                g2.fill(new RoundRectangle2D.Float(x - i, y - i + 3, w + i * 2, h + i * 2, radius, radius));
            }

            g2.setColor(bg);
            g2.fill(new RoundRectangle2D.Float(x, y, w, h, radius, radius));
            g2.setColor(BORDER);
            g2.draw(new RoundRectangle2D.Float(x, y, w - 1, h - 1, radius, radius));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Rounded, gradient-filled button with a hover state. */
    private static class RoundedButton extends JButton {
        private final Color base;
        private final Color hover;
        private boolean hovering = false;

        RoundedButton(String text, Color base, Color hover) {
            super(text);
            this.base = base;
            this.hover = hover;
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setForeground(Color.WHITE);
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovering = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color fill = isEnabled() ? (hovering ? hover : base) : new Color(0xC5C8D6);
            GradientPaint gp = new GradientPaint(0, 0, fill.brighter(), 0, getHeight(), fill);
            g2.setPaint(gp);
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 10, 10));
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /** Circular avatar drawing the segment's initials in its accent color. */
    private static class AvatarPanel extends JPanel {
        private String letters = "?";
        private Color color = ACCENT;

        AvatarPanel() {
            setOpaque(false);
            setPreferredSize(new Dimension(58, 58));
            setMaximumSize(new Dimension(58, 58));
        }

        void setLetters(String letters) {
            this.letters = letters.isEmpty() ? "?" : letters;
            repaint();
        }

        void setColor(Color color) {
            this.color = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gp = new GradientPaint(0, 0, color.brighter(), getWidth(), getHeight(), color.darker());
            g2.setPaint(gp);
            g2.fill(new Ellipse2D.Float(0, 0, getWidth(), getHeight()));
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 19));
            FontMetrics fm = g2.getFontMetrics();
            int textWidth = fm.stringWidth(letters);
            g2.drawString(letters, (getWidth() - textWidth) / 2f, (getHeight() + fm.getAscent() / 2f) / 2f + 2);
            g2.dispose();
        }
    }
}
