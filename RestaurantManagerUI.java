import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class RestaurantManagerUI extends JFrame {

    // Velvet red palette
    Color red = new Color(105, 18, 35);
    Color darkRed = new Color(75, 12, 25);
    Color cream = new Color(248, 243, 236);
    Color gold = new Color(202, 164, 92);
    Color white = Color.WHITE;

    JPanel content;
    DefaultTableModel model;

    public RestaurantManagerUI() {
        setTitle("Velvet Restaurant Manager");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Sidebar
        JPanel sidebar = new JPanel();
        sidebar.setBackground(darkRed);
        sidebar.setPreferredSize(new Dimension(230, 700));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  VELVET");
        logo.setForeground(gold);
        logo.setFont(new Font("Serif", Font.BOLD, 28));
        logo.setBorder(BorderFactory.createEmptyBorder(35, 15, 10, 10));

        JLabel sub = new JLabel("  RESTAURANT");
        sub.setForeground(white);
        sub.setFont(new Font("SansSerif", Font.PLAIN, 12));
        sub.setBorder(BorderFactory.createEmptyBorder(0, 15, 40, 10));

        sidebar.add(logo);
        sidebar.add(sub);

        String[] buttons = {
                "Dashboard",
                "New Order",
                "Orders",
                "Menu Management"
        };

        for (String name : buttons) {
            JButton btn = new JButton(name);
            btn.setMaximumSize(new Dimension(230, 50));
            btn.setPreferredSize(new Dimension(230, 50));
            btn.setAlignmentX(Component.LEFT_ALIGNMENT);
            btn.setBackground(darkRed);
            btn.setForeground(white);
            btn.setFont(new Font("SansSerif", Font.PLAIN, 15));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 10));

            btn.addActionListener(e -> showPage(name));

            sidebar.add(btn);
        }

        // Main content
        content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BorderLayout());

        add(sidebar, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);

        showPage("Dashboard");
        setVisible(true);
    }

    void showPage(String page) {
        content.removeAll();

        if (page.equals("Dashboard")) {
            dashboard();
        } else if (page.equals("New Order")) {
            newOrder();
        } else if (page.equals("Orders")) {
            orders();
        } else {
            menuManagement();
        }

        content.revalidate();
        content.repaint();
    }

    JLabel title(String text) {
        JLabel l = new JLabel(text);
        l.setFont(new Font("Serif", Font.BOLD, 30));
        l.setForeground(red);
        l.setBorder(BorderFactory.createEmptyBorder(25, 30, 20, 10));
        return l;
    }

    JPanel card(String text, String value) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(white);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 220, 210)),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        JLabel t = new JLabel(text);
        t.setForeground(Color.GRAY);
        t.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel v = new JLabel(value);
        v.setForeground(red);
        v.setFont(new Font("Serif", Font.BOLD, 32));

        p.add(t);
        p.add(Box.createVerticalStrut(15));
        p.add(v);

        return p;
    }

    void dashboard() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(cream);

        page.add(title("Dashboard"), BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 20));
        cards.setBackground(cream);
        cards.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));

        cards.add(card("Total Orders", "24"));
        cards.add(card("Completed", "18"));
        cards.add(card("Pending", "6"));

        JLabel welcome = new JLabel(
                "Welcome to Velvet Restaurant Management",
                SwingConstants.CENTER
        );
        welcome.setFont(new Font("Serif", Font.ITALIC, 23));
        welcome.setForeground(red);

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(cream);
        center.add(cards, BorderLayout.NORTH);
        center.add(welcome, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);
        content.add(page);
    }

    void newOrder() {
        JPanel page = new JPanel();
        page.setBackground(cream);
        page.setLayout(new BoxLayout(page, BoxLayout.Y_AXIS));

        page.add(title("Create New Order"));

        JTextField customer = new JTextField();
        JTextField item = new JTextField();
        JTextField quantity = new JTextField();

        page.add(field("Customer Name", customer));
        page.add(field("Order Item", item));
        page.add(field("Quantity", quantity));

        JButton add = new JButton("Add Order");
        add.setBackground(red);
        add.setForeground(white);
        add.setFocusPainted(false);
        add.setFont(new Font("SansSerif", Font.BOLD, 16));

        add.setAlignmentX(Component.LEFT_ALIGNMENT);
        add.setMaximumSize(new Dimension(200, 45));

        add.addActionListener(e -> {
            if (customer.getText().isEmpty() ||
                    item.getText().isEmpty() ||
                    quantity.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields.");
                return;
            }

            try {
                int q = Integer.parseInt(quantity.getText());

                if (q <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Quantity must be positive.");
                    return;
                }

                if (model != null) {
                    model.addRow(new Object[]{
                            customer.getText(),
                            item.getText(),
                            q,
                            "Pending"
                    });
                }

                JOptionPane.showMessageDialog(this,
                        "Order added successfully!");

                customer.setText("");
                item.setText("");
                quantity.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Quantity must be a number.");
            }
        });

        page.add(Box.createVerticalStrut(20));
        page.add(add);

        content.add(page, BorderLayout.CENTER);
    }

    JPanel field(String label, JTextField input) {
        JPanel p = new JPanel();
        p.setBackground(cream);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        JLabel l = new JLabel(label);
        l.setForeground(red);
        l.setFont(new Font("SansSerif", Font.BOLD, 15));

        input.setMaximumSize(new Dimension(500, 40));
        input.setPreferredSize(new Dimension(500, 40));
        input.setFont(new Font("SansSerif", Font.PLAIN, 15));

        p.add(l);
        p.add(Box.createVerticalStrut(8));
        p.add(input);

        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        return p;
    }

    void orders() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(cream);

        page.add(title("Orders"), BorderLayout.NORTH);

        String[] columns = {
                "Customer", "Item", "Quantity", "Status"
        };

        model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setRowHeight(35);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.getTableHeader().setBackground(red);
        table.getTableHeader().setForeground(white);
        table.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder(20, 30, 30, 30));

        page.add(scroll, BorderLayout.CENTER);

        content.add(page);
    }

    void menuManagement() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(cream);

        page.add(title("Menu Management"), BorderLayout.NORTH);

        JLabel message = new JLabel(
                "Manage your restaurant menu here.",
                SwingConstants.CENTER
        );
        message.setFont(new Font("Serif", Font.ITALIC, 22));
        message.setForeground(red);

        page.add(message, BorderLayout.CENTER);

        content.add(page);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RestaurantManagerUI());
    }
}