import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;

public class SalonApp extends JFrame {

    Color pink = new Color(235, 150, 180);
    Color darkPink = new Color(190, 90, 130);
    Color lightPink = new Color(255, 239, 245);
    Color cream = new Color(255, 250, 247);
    Color purple = new Color(145, 115, 170);
    Color gold = new Color(205, 165, 95);
    Color textColor = new Color(75, 55, 65);

    Font headingFont = new Font("Serif", Font.BOLD, 30);
    Font subHeadingFont = new Font("SansSerif", Font.BOLD, 19);
    Font normalFont = new Font("SansSerif", Font.PLAIN, 14);

    JPanel mainPanel;
    CardLayout cardLayout;

    ArrayList<String[]> customers = new ArrayList<>();
    ArrayList<String[]> appointments = new ArrayList<>();

    String[] services = {
        "Hair Styling",
        "Facial Treatment",
        "Manicure",
        "Makeup",
        "Hair Spa",
        "Bridal Makeup"
    };

    int[] prices = {2500, 3000, 1500, 5000, 3500, 15000};

    // Hair Styling ki image code ke andar hi hai (alag file ki zaroorat nahi)
    String[] hairImageParts = {
        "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"
    };

    public SalonApp() {
        setTitle("VELORA BEAUTY LOUNGE");
        setSize(1200, 750);
        setMinimumSize(new Dimension(900, 600));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(cream);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(cream);

        mainPanel.add(homePage(), "Home");
        mainPanel.add(servicesPage(), "Services");
        mainPanel.add(customersPage(), "Customers");
        mainPanel.add(appointmentsPage(), "Appointments");
        mainPanel.add(reportsPage(), "Reports");

        add(mainPanel);
        cardLayout.show(mainPanel, "Home");
        setVisible(true);
    }

    JPanel createPage() {
        JPanel panel = new JPanel();
        panel.setBackground(cream);
        panel.setLayout(new BorderLayout());
        return panel;
    }

    JLabel heading(String text) {
        JLabel label = new JLabel(text);
        label.setFont(headingFont);
        label.setForeground(darkPink);
        return label;
    }

    JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(darkPink);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(12, 22, 12, 22));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    JPanel topBar() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Color.WHITE);
        top.setBorder(new EmptyBorder(18, 25, 18, 25));

        JLabel logo = new JLabel("VELORA  BEAUTY LOUNGE");
        logo.setFont(new Font("Serif", Font.BOLD, 25));
        logo.setForeground(darkPink);

        JLabel tagline = new JLabel("Elegance • Beauty • Confidence");
        tagline.setFont(new Font("Serif", Font.ITALIC, 15));
        tagline.setForeground(purple);

        JPanel titles = new JPanel();
        titles.setOpaque(false);
        titles.setLayout(new BoxLayout(titles, BoxLayout.Y_AXIS));
        titles.add(logo);
        titles.add(Box.createVerticalStrut(5));
        titles.add(tagline);

        top.add(titles, BorderLayout.WEST);
        return top;
    }

    JPanel sideBar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(210, 0));
        side.setBackground(new Color(250, 224, 235));
        side.setLayout(new GridLayout(7, 1, 8, 8));
        side.setBorder(new EmptyBorder(25, 15, 25, 15));

        String[] menu = {
            "HOME",
            "SERVICES",
            "CUSTOMERS",
            "APPOINTMENTS",
            "REPORTS"
        };

        String[] pages = {
            "Home",
            "Services",
            "Customers",
            "Appointments",
            "Reports"
        };

        for (int i = 0; i < menu.length; i++) {
            JButton button = createButton(menu[i]);
            button.setBackground(i == 0 ? darkPink : purple);

            String page = pages[i];
            button.addActionListener(e -> {
                cardLayout.show(mainPanel, page);
            });

            side.add(button);
        }

        JLabel footer = new JLabel(
            "<html><center>Made with elegance<br>VELORA © 2026</center></html>",
            SwingConstants.CENTER
        );
        footer.setForeground(darkPink);
        footer.setFont(new Font("Serif", Font.ITALIC, 13));
        side.add(footer);

        return side;
    }

    JPanel pageLayout(String title) {
        JPanel page = createPage();
        page.add(topBar(), BorderLayout.NORTH);
        page.add(sideBar(), BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 30, 25, 30));

        content.add(heading(title), BorderLayout.NORTH);
        page.add(content, BorderLayout.CENTER);

        return page;
    }

    // Embedded image, local file ya URL load karta hai.
    // Agar local file na mile to hair wali backup URL use hoti hai.
    JLabel loadImage(String source, int width, int height) {
        JLabel label = new JLabel();
        label.setPreferredSize(new Dimension(width, height));
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setOpaque(true);
        label.setBackground(lightPink);

        String hairBackupUrl =
            "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500";

        try {
            ImageIcon icon;

            if (source.equals("HAIR_EMBEDDED")) {
                byte[] data = java.util.Base64.getDecoder().decode(
                    String.join("", hairImageParts)
                );
                icon = new ImageIcon(data);
            } else if (source.startsWith("http")) {
                icon = new ImageIcon(new URL(source));
            } else if (new File(source).exists()) {
                icon = new ImageIcon(source);
            } else {
                icon = new ImageIcon(new URL(hairBackupUrl));
            }

            if (icon.getIconWidth() <= 0) {
                throw new Exception("Image not found");
            }

            Image image = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH
            );
            label.setIcon(new ImageIcon(image));
        } catch (Exception e) {
            label.setText("VELORA BEAUTY");
            label.setForeground(darkPink);
            label.setFont(subHeadingFont);
        }

        return label;
    }

    JPanel homePage() {
        JPanel page = pageLayout("Welcome to Velora");

        JPanel content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JPanel banner = new JPanel(new BorderLayout(20, 10));
        banner.setBackground(new Color(255, 230, 240));
        banner.setBorder(new EmptyBorder(25, 25, 25, 25));

        JPanel welcome = new JPanel();
        welcome.setOpaque(false);
        welcome.setLayout(new BoxLayout(welcome, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Discover Your Beauty");
        title.setFont(new Font("Serif", Font.BOLD, 32));
        title.setForeground(darkPink);

        JLabel line1 = new JLabel("Luxury Beauty & Salon Experience");
        line1.setFont(new Font("SansSerif", Font.PLAIN, 17));
        line1.setForeground(textColor);

        JLabel line2 = new JLabel("Feel Beautiful. Feel Confident.");
        line2.setFont(new Font("Serif", Font.ITALIC, 19));
        line2.setForeground(purple);

        JButton bookButton = createButton("BOOK APPOINTMENT");
        bookButton.addActionListener(e ->
            cardLayout.show(mainPanel, "Appointments")
        );

        welcome.add(title);
        welcome.add(Box.createVerticalStrut(15));
        welcome.add(line1);
        welcome.add(Box.createVerticalStrut(8));
        welcome.add(line2);
        welcome.add(Box.createVerticalStrut(20));
        welcome.add(bookButton);

        JLabel bannerImage = loadImage(
            "https://images.unsplash.com/photo-1560066984-138dadb4c035?w=700",
            390, 230
        );

        banner.add(welcome, BorderLayout.CENTER);
        banner.add(bannerImage, BorderLayout.EAST);

        content.add(banner);
        content.add(Box.createVerticalStrut(25));

        JLabel galleryTitle = new JLabel("Our Beauty Gallery");
        galleryTitle.setFont(subHeadingFont);
        galleryTitle.setForeground(darkPink);
        galleryTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(galleryTitle);
        content.add(Box.createVerticalStrut(15));

        JPanel gallery = new JPanel(new GridLayout(1, 3, 15, 15));
        gallery.setBackground(cream);

        String[] images = {
            "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500",
            "https://images.unsplash.com/photo-1487412947147-5cebf100ffc2?w=500",
            "https://images.unsplash.com/photo-1521590832167-7bcbfaa6381f?w=500"
        };

        String[] captions = {
            "Hair Styling",
            "Makeup",
            "Salon Experience"
        };

        for (int i = 0; i < images.length; i++) {
            JPanel card = new JPanel(new BorderLayout(5, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(new EmptyBorder(10, 10, 10, 10));

            JLabel photo = loadImage(images[i], 220, 145);

            JLabel caption = new JLabel(captions[i], SwingConstants.CENTER);
            caption.setFont(subHeadingFont);
            caption.setForeground(darkPink);

            card.add(photo, BorderLayout.CENTER);
            card.add(caption, BorderLayout.SOUTH);

            gallery.add(card);
        }

        content.add(gallery);
        content.add(Box.createVerticalStrut(25));

        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 15));
        stats.setBackground(cream);

        stats.add(statCard("06+", "Premium Services"));
        stats.add(statCard("100%", "Beauty Care"));
        stats.add(statCard("Luxury", "Salon Experience"));

        content.add(stats);

        page.add(new JScrollPane(content), BorderLayout.CENTER);

        return page;
    }

    JPanel statCard(String number, String description) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(18, 15, 18, 15));

        JLabel value = new JLabel(number);
        value.setFont(new Font("Serif", Font.BOLD, 27));
        value.setForeground(darkPink);
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel(description);
        name.setFont(normalFont);
        name.setForeground(textColor);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(value);
        card.add(Box.createVerticalStrut(7));
        card.add(name);

        return card;
    }

    JPanel servicesPage() {
        JPanel page = pageLayout("Our Premium Services");

        JPanel content = new JPanel(new GridLayout(2, 3, 18, 18));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        String[] imageUrls = {
            "HAIR_EMBEDDED",
            "https://images.unsplash.com/photo-1516975080664-ed2fc6a32937?w=500",
            "https://images.unsplash.com/photo-1604654894610-df63bc536371?w=500",
            "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=500",
            "https://images.unsplash.com/photo-1600948836101-f9ffda59d250?w=500",
            "https://images.unsplash.com/photo-1487412947147-5cebf100ffc2?w=500"
        };

        for (int i = 0; i < services.length; i++) {
            JPanel card = new JPanel(new BorderLayout(8, 8));
            card.setBackground(Color.WHITE);
            card.setBorder(new CompoundBorder(
                new LineBorder(new Color(245, 205, 220), 1),
                new EmptyBorder(12, 12, 12, 12)
            ));

            JLabel photo = loadImage(imageUrls[i], 250, 145);

            JLabel name = new JLabel(services[i], SwingConstants.CENTER);
            name.setFont(subHeadingFont);
            name.setForeground(darkPink);

            JLabel price = new JLabel(
                "Rs. " + prices[i],
                SwingConstants.CENTER
            );
            price.setFont(new Font("SansSerif", Font.BOLD, 15));
            price.setForeground(purple);

            JPanel details = new JPanel(new GridLayout(2, 1, 5, 5));
            details.setBackground(Color.WHITE);
            details.add(name);
            details.add(price);

            card.add(photo, BorderLayout.CENTER);
            card.add(details, BorderLayout.SOUTH);

            content.add(card);
        }

        page.add(new JScrollPane(content), BorderLayout.CENTER);
        return page;
    }

    JPanel customersPage() {
        JPanel page = pageLayout("Customer Management");

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel info = new JLabel("Add and manage your salon customers");
        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setForeground(textColor);

        String[] columns = {"Customer Name", "Phone Number"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setFont(normalFont);
        table.setRowHeight(30);
        table.getTableHeader().setFont(subHeadingFont);
        table.getTableHeader().setBackground(new Color(250, 224, 235));
        table.setSelectionBackground(new Color(255, 220, 235));

        JPanel form = new JPanel(new GridLayout(1, 3, 12, 12));
        form.setBackground(cream);

        JTextField nameField = new JTextField();
        JTextField phoneField = new JTextField();

        nameField.setFont(normalFont);
        phoneField.setFont(normalFont);

        nameField.setBorder(BorderFactory.createTitledBorder("Customer Name"));
        phoneField.setBorder(BorderFactory.createTitledBorder("Phone Number"));

        JButton addButton = createButton("ADD CUSTOMER");
        JButton deleteButton = createButton("DELETE SELECTED");

        addButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please enter customer name and phone number."
                );
                return;
            }

            model.addRow(new Object[]{name, phone});
            customers.add(new String[]{name, phone});

            nameField.setText("");
            phoneField.setText("");

            JOptionPane.showMessageDialog(
                this, "Customer added successfully!"
            );
        });

        deleteButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select a customer first."
                );
                return;
            }

            String customerName = model.getValueAt(selected, 0).toString();

            model.removeRow(selected);

            for (int i = 0; i < customers.size(); i++) {
                if (customers.get(i)[0].equals(customerName)) {
                    customers.remove(i);
                    break;
                }
            }

            JOptionPane.showMessageDialog(
                this, "Customer deleted successfully!"
            );
        });

        form.add(nameField);
        form.add(phoneField);
        form.add(addButton);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(cream);
        bottom.add(deleteButton);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(cream);
        top.add(info, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(bottom, BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);

        return page;
    }

    JPanel appointmentsPage() {
        JPanel page = pageLayout("Appointment Management");

        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(cream);
        content.setBorder(new EmptyBorder(25, 25, 25, 25));

        JLabel info = new JLabel("Book and manage salon appointments");
        info.setFont(new Font("SansSerif", Font.PLAIN, 16));
        info.setForeground(textColor);

        String[] columns = {
            "Customer", "Service", "Price", "Date", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        table.setFont(normalFont);
        table.setRowHeight(30);
        table.getTableHeader().setFont(subHeadingFont);
        table.getTableHeader().setBackground(new Color(250, 224, 235));

        JPanel form = new JPanel(new GridLayout(1, 4, 10, 10));
        form.setBackground(cream);

        JTextField customerField = new JTextField();
        JTextField dateField = new JTextField();

        customerField.setBorder(
            BorderFactory.createTitledBorder("Customer Name")
        );

        dateField.setBorder(
            BorderFactory.createTitledBorder("Date (DD-MM-YYYY)")
        );

        String[] serviceOptions = services.clone();
        JComboBox<String> serviceBox = new JComboBox<>(serviceOptions);
        serviceBox.setBorder(
            BorderFactory.createTitledBorder("Select Service")
        );

        JButton bookButton = createButton("BOOK NOW");

        bookButton.addActionListener(e -> {
            String customer = customerField.getText().trim();
            String date = dateField.getText().trim();
            String service = serviceBox.getSelectedItem().toString();

            if (customer.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this, "Please enter customer name and date."
                );
                return;
            }

            int price = 0;

            for (int i = 0; i < services.length; i++) {
                if (services[i].equals(service)) {
                    price = prices[i];
                    break;
                }
            }

            String[] appointment = {
                customer,
                service,
                String.valueOf(price),
                date,
                "Pending"
            };

            appointments.add(appointment);
            model.addRow(appointment);

            customerField.setText("");
            dateField.setText("");

            JOptionPane.showMessageDialog(
                this, "Appointment booked successfully!"
            );
        });

        form.add(customerField);
        form.add(serviceBox);
        form.add(dateField);
        form.add(bookButton);

        JButton completeButton = createButton("MARK COMPLETED");
        JButton cancelButton = createButton("CANCEL APPOINTMENT");

        completeButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select an appointment."
                );
                return;
            }

            model.setValueAt("Completed", selected, 4);
            appointments.get(selected)[4] = "Completed";

            JOptionPane.showMessageDialog(
                this, "Appointment completed!"
            );
        });

        cancelButton.addActionListener(e -> {
            int selected = table.getSelectedRow();

            if (selected == -1) {
                JOptionPane.showMessageDialog(
                    this, "Please select an appointment."
                );
                return;
            }

            model.setValueAt("Cancelled", selected, 4);
            appointments.get(selected)[4] = "Cancelled";

            JOptionPane.showMessageDialog(
                this, "Appointment cancelled!"
            );
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setBackground(cream);
        actions.add(completeButton);
        actions.add(cancelButton);

        JPanel top = new JPanel(new BorderLayout(5, 15));
        top.setBackground(cream);
        top.add(info, BorderLayout.NORTH);
        top.add(form, BorderLayout.CENTER);

        content.add(top, BorderLayout.NORTH);
        content.add(new JScrollPane(table), BorderLayout.CENTER);
        content.add(actions, BorderLayout.SOUTH);

        page.add(content, BorderLayout.CENTER);

        return page;
    }

    JPanel reportsPage() {
        JPanel page = pageLayout("Salon Reports");

        JPanel content = new JPanel();
        content.setBackground(cream);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel info = new JLabel("Your Salon Business Overview");
        info.setFont(new Font("Serif", Font.BOLD, 25));
        info.setForeground(darkPink);
        info.setAlignmentX(Component.LEFT_ALIGNMENT);

        content.add(info);
        content.add(Box.createVerticalStrut(25));

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(cream);

        JLabel customerCount = new JLabel();
        JLabel appointmentCount = new JLabel();
        JLabel revenueCount = new JLabel();

        cards.add(reportCard("Total Customers", customerCount));
        cards.add(reportCard("Total Appointments", appointmentCount));
        cards.add(reportCard("Total Revenue", revenueCount));

        JButton refreshButton = createButton("REFRESH REPORTS");
        refreshButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        refreshButton.addActionListener(e -> {
            int totalRevenue = 0;
            int completed = 0;

            for (String[] appointment : appointments) {
                if (appointment[4].equals("Completed")) {
                    totalRevenue += Integer.parseInt(appointment[2]);
                    completed++;
                }
            }

            customerCount.setText(String.valueOf(customers.size()));
            appointmentCount.setText(String.valueOf(appointments.size()));
            revenueCount.setText("Rs. " + totalRevenue);

            JOptionPane.showMessageDialog(
                this, "Reports updated successfully!"
            );
        });

        content.add(cards);
        content.add(Box.createVerticalStrut(25));
        content.add(refreshButton);

        page.add(new JScrollPane(content), BorderLayout.CENTER);

        return page;
    }

    JPanel reportCard(String title, JLabel value) {
        JPanel card = new JPanel();
        card.setBackground(Color.WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(25, 15, 25, 15));

        JLabel heading = new JLabel(title);
        heading.setFont(subHeadingFont);
        heading.setForeground(purple);
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        value.setText("0");
        value.setFont(new Font("Serif", Font.BOLD, 25));
        value.setForeground(darkPink);
        value.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(heading);
        card.add(Box.createVerticalStrut(15));
        card.add(value);

        return card;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SalonApp();
        });
    }
}