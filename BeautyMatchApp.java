import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.*;

public class BeautyMatchApp extends JFrame {

    private String selectedSkinType;
    private JLabel skinTypeDisplay;

    private JCheckBox acneBox, drynessBox, sensitivityBox, oilinessBox, darkSpotsBox;
    private JCheckBox naturalBox, veganBox, budgetBox;

    private JPanel productPanel;
    private final DefaultListModel<String> wishlistModel = new DefaultListModel<>();
    private final JList<String> wishlistList = new JList<>(wishlistModel);

    private final ArrayList<Product> currentRecommendations = new ArrayList<>();

    public BeautyMatchApp() {
        askSkinType();
        initializeUI();
    }

    private void askSkinType() {
        String[] types = {"Oily", "Dry", "Combination", "Sensitive", "Normal"};
        selectedSkinType = (String) JOptionPane.showInputDialog(
                null,
                "Select your skin type:",
                "BeautyMatch",
                JOptionPane.QUESTION_MESSAGE,
                null,
                types,
                types[0]
        );

        if (selectedSkinType == null) System.exit(0);
    }

    private void initializeUI() {
        setTitle("BeautyMatch");
        setSize(1200, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBorder(new EmptyBorder(15, 15, 15, 15));
        main.setBackground(new Color(248, 244, 255));

        JLabel header = new JLabel("BeautyMatch Dashboard", SwingConstants.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 26));
        header.setForeground(new Color(123, 63, 228));

        main.add(header, BorderLayout.NORTH);
        main.add(createInputPanel(), BorderLayout.WEST);
        main.add(createCenterPanel(), BorderLayout.CENTER);
        main.add(createWishlistPanel(), BorderLayout.EAST);

        add(main);
        setVisible(true);
    }

    private JPanel createInputPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Color.WHITE);
        p.setBorder(createPanelBorder("User Preferences"));
        p.setPreferredSize(new Dimension(300, 550));

        skinTypeDisplay = new JLabel("Skin Type: " + selectedSkinType);
        skinTypeDisplay.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton change = new JButton("Change Skin Type");
        styleButton(change, new Color(186, 104, 200), Color.WHITE);
        change.setAlignmentX(Component.LEFT_ALIGNMENT);

        change.addActionListener(e -> {
            askSkinType();
            skinTypeDisplay.setText("Skin Type: " + selectedSkinType);
        });

        p.add(skinTypeDisplay);
        p.add(Box.createRigidArea(new Dimension(0, 10)));
        p.add(change);

        p.add(Box.createRigidArea(new Dimension(0, 15)));
        p.add(new JLabel("Skin Concerns:"));

        acneBox = new JCheckBox("Acne");
        drynessBox = new JCheckBox("Dryness");
        sensitivityBox = new JCheckBox("Sensitivity");
        oilinessBox = new JCheckBox("Oiliness");
        darkSpotsBox = new JCheckBox("Dark Spots");

        for (JCheckBox b : new JCheckBox[]{
                acneBox, drynessBox, sensitivityBox, oilinessBox, darkSpotsBox}) {
            styleCheckBox(b);
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(b);
        }

        p.add(Box.createRigidArea(new Dimension(0, 15)));
        p.add(new JLabel("Preferences:"));

        naturalBox = new JCheckBox("Natural");
        veganBox = new JCheckBox("Vegan");
        budgetBox = new JCheckBox("Budget-Friendly");

        for (JCheckBox b : new JCheckBox[]{
                naturalBox, veganBox, budgetBox}) {
            styleCheckBox(b);
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            p.add(b);
        }

        p.add(Box.createRigidArea(new Dimension(0, 20)));

        JButton rec = new JButton("Get Recommendations");
        JButton reset = new JButton("Reset");

        styleButton(rec, new Color(171, 71, 188), Color.WHITE);
        styleButton(reset, new Color(255, 112, 67), Color.WHITE);

        rec.setAlignmentX(Component.LEFT_ALIGNMENT);
        reset.setAlignmentX(Component.LEFT_ALIGNMENT);

        rec.addActionListener(e -> generateRecommendations());
        reset.addActionListener(e -> resetForm());

        p.add(rec);
        p.add(Box.createRigidArea(new Dimension(0, 10)));
        p.add(reset);

        return p;
    }

    private JPanel createCenterPanel() {
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(Color.WHITE);
        center.setBorder(createPanelBorder("Recommended Products"));

        productPanel = new JPanel();
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        productPanel.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(productPanel);
        scroll.setBorder(null);

        center.add(scroll, BorderLayout.CENTER);
        return center;
    }

    private JPanel createWishlistPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(createPanelBorder("Wishlist"));
        panel.setPreferredSize(new Dimension(250, 550));

        wishlistList.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JButton remove = new JButton("Remove Selected");
        styleButton(remove, new Color(239, 83, 80), Color.WHITE);

        remove.addActionListener(e -> {
            int i = wishlistList.getSelectedIndex();
            if (i != -1) {
                wishlistModel.remove(i);
            } else {
                JOptionPane.showMessageDialog(this, "Select item first.");
            }
        });

        panel.add(new JScrollPane(wishlistList), BorderLayout.CENTER);
        panel.add(remove, BorderLayout.SOUTH);

        return panel;
    }

    private void generateRecommendations() {
        currentRecommendations.clear();
        productPanel.removeAll();

        switch (selectedSkinType) {
            case "Oily":
                add("Cetaphil Oily Skin Cleanser");
                break;
            case "Dry":
                add("CeraVe Moisturizing Cream");
                break;
            case "Sensitive":
                add("La Roche Cleanser");
                break;
            case "Combination":
                add("Neutrogena Hydro Boost");
                break;
            case "Normal":
                add("Fresh Soy Cleanser");
                break;
        }

        if (acneBox.isSelected()) add("PanOxyl");
        if (drynessBox.isSelected()) add("Hyaluronic Serum");
        if (sensitivityBox.isSelected()) add("Aloe Vera Gel");

        for (Product p : currentRecommendations) {
            productPanel.add(createCard(p));
            productPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        productPanel.revalidate();
        productPanel.repaint();
    }

    private void add(String name) {
        currentRecommendations.add(new Product(name));
    }

    private JPanel createCard(Product p) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        card.setBackground(new Color(250, 250, 250));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JLabel name = new JLabel(p.name);

        JButton save = new JButton("Save");
        save.addActionListener(e -> wishlistModel.addElement(p.name));

        card.add(name, BorderLayout.CENTER);
        card.add(save, BorderLayout.EAST);

        return card;
    }

    private void resetForm() {
        for (JCheckBox b : new JCheckBox[]{
                acneBox, drynessBox, sensitivityBox,
                oilinessBox, darkSpotsBox,
                naturalBox, veganBox, budgetBox}) {
            b.setSelected(false);
        }

        productPanel.removeAll();
        productPanel.repaint();
        currentRecommendations.clear();
    }

    private TitledBorder createPanelBorder(String title) {
        return BorderFactory.createTitledBorder(title);
    }

    private void styleButton(JButton b, Color bg, Color fg) {
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFocusPainted(false);
    }

    private void styleCheckBox(JCheckBox b) {
        b.setBackground(Color.WHITE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BeautyMatchApp::new);
    }

    static class Product {
        String name;

        Product(String n) {
            name = n;
        }
    }
}
