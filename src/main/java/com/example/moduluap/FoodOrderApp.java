package com.example.moduluap;

import com.example.moduluap.model.Order;
import com.example.moduluap.model.History;
import com.example.moduluap.service.OrderService;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.io.IOException;
import java.util.Locale;

public class FoodOrderApp extends JFrame {

    private static final Color NAVY = new Color(30, 41, 59);
    private static final Color TEAL = new Color(13, 148, 136);
    private static final Color BG = new Color(241, 245, 249);
    private static final Color INK = new Color(51, 65, 85);

    private final CardLayout cards = new CardLayout();
    private final JPanel pages = new JPanel(cards);

    private OrderService service;

    private DefaultTableModel orderModel;
    private DefaultTableModel historyModel;

    private JTable orderTable;
    private JTextField searchField;

    private JTextField customerField;
    private JTextField foodField;
    private JTextField priceField;
    private JTextField quantityField;

    private JLabel dashboardOrders;
    private JLabel dashboardRevenue;
    private JLabel dashboardHistory;

    private int editingId = -1;

    public FoodOrderApp() {
        super("RasaKita | Food Order Manager");

        try {
            service = new OrderService();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    null,
                    "Gagal membaca data: " + ex.getMessage(),
                    "Kesalahan",
                    JOptionPane.ERROR_MESSAGE
            );
            service = null;
        }

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(1180, 760);
        setMinimumSize(new Dimension(1050, 680));
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        add(createSidebar(), BorderLayout.WEST);

        pages.setBackground(BG);

        pages.add(createDashboard(), "DASHBOARD");
        pages.add(createOrdersPage(), "ORDERS");
        pages.add(createFormPage(), "FORM");
        pages.add(createHistoryPage(), "HISTORY");

        add(pages, BorderLayout.CENTER);

        refreshAll();
        cards.show(pages, "DASHBOARD");
    }

    private JPanel createSidebar() {
        JPanel side = new JPanel();
        side.setPreferredSize(new Dimension(225, 0));
        side.setBackground(NAVY);
        side.setBorder(
                BorderFactory.createEmptyBorder(28, 17, 20, 17)
        );
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("RasaKita");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel sub = new JLabel("FOOD ORDER MANAGER");
        sub.setForeground(new Color(148, 163, 184));
        sub.setFont(new Font("Arial", Font.BOLD, 10));

        side.add(logo);
        side.add(Box.createVerticalStrut(4));
        side.add(sub);
        side.add(Box.createVerticalStrut(42));

        side.add(nav("⌂   Dashboard", "DASHBOARD"));
        side.add(Box.createVerticalStrut(9));

        side.add(nav("▤   Daftar Pesanan", "ORDERS"));
        side.add(Box.createVerticalStrut(9));

        side.add(nav("＋   Input Pesanan", "FORM"));
        side.add(Box.createVerticalStrut(9));

        side.add(nav("◷   Riwayat", "HISTORY"));

        side.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("Java Swing • UAP 2025/2026");
        footer.setForeground(new Color(148, 163, 184));
        footer.setFont(new Font("Arial", Font.PLAIN, 11));

        side.add(footer);

        return side;
    }

    private JButton nav(String text, String page) {
        JButton b = new JButton(text);

        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        b.setAlignmentX(Component.LEFT_ALIGNMENT);
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setBackground(new Color(51, 65, 85));
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorderPainted(false);

        b.setBorder(
                BorderFactory.createEmptyBorder(0, 13, 0, 8)
        );

        b.addActionListener(e -> {
            if (page.equals("FORM")) {
                clearForm();
            }

            refreshAll();
            cards.show(pages, page);
        });

        return b;
    }

    private JPanel createDashboard() {
        JPanel p = page();

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS)
        );

        content.add(heading(
                "Ringkasan Hari Ini",
                "Pantau aktivitas pemesanan di RasaKita."
        ));

        content.add(Box.createVerticalStrut(26));

        JPanel stats = new JPanel(
                new GridLayout(1, 3, 16, 16)
        );
        stats.setOpaque(false);

        dashboardOrders = new JLabel("0");
        dashboardRevenue = new JLabel("Rp0");
        dashboardHistory = new JLabel("0");

        stats.add(statCard(
                "TOTAL PESANAN",
                dashboardOrders,
                "Jumlah pesanan tersimpan"
        ));

        stats.add(statCard(
                "NILAI PESANAN",
                dashboardRevenue,
                "Akumulasi total pesanan"
        ));

        stats.add(statCard(
                "AKTIVITAS TERCATAT",
                dashboardHistory,
                "Tambah, ubah, dan hapus"
        ));

        content.add(stats);
        content.add(Box.createVerticalStrut(22));

        JPanel welcome = card();
        welcome.setLayout(
                new BoxLayout(welcome, BoxLayout.Y_AXIS)
        );

        JLabel title = new JLabel(
                "Kelola pesanan dengan mudah"
        );
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(NAVY);

        JLabel body = new JLabel(
                "Tambahkan pesanan baru, cari data pelanggan, "
                        + "atau tinjau riwayat perubahan."
        );
        body.setForeground(INK);

        JButton add = button("＋ Buat Pesanan", TEAL);

        add.setAlignmentX(Component.LEFT_ALIGNMENT);
        add.addActionListener(e -> {
            clearForm();
            cards.show(pages, "FORM");
        });

        welcome.add(title);
        welcome.add(Box.createVerticalStrut(9));
        welcome.add(body);
        welcome.add(Box.createVerticalStrut(19));
        welcome.add(add);

        content.add(welcome);
        p.add(content, BorderLayout.NORTH);

        return p;
    }

    private JPanel statCard(
            String caption, JLabel value, String note) {

        JPanel c = card();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));

        JLabel cap = new JLabel(caption);
        cap.setForeground(new Color(100, 116, 139));
        cap.setFont(new Font("Arial", Font.BOLD, 11));

        value.setForeground(NAVY);
        value.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel n = new JLabel(note);
        n.setForeground(new Color(100, 116, 139));
        n.setFont(new Font("Arial", Font.PLAIN, 11));

        c.add(cap);
        c.add(Box.createVerticalStrut(12));
        c.add(value);
        c.add(Box.createVerticalStrut(7));
        c.add(n);

        return c;
    }

    private JPanel createOrdersPage() {
        JPanel p = page();

        p.add(heading(
                "Daftar Pesanan",
                "Cari pesanan dan klik judul kolom untuk mengurutkan."
        ), BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setOpaque(false);

        JPanel tools = new JPanel(new BorderLayout(12, 0));
        tools.setOpaque(false);

        searchField = new JTextField();
        searchField.setFont(new Font("Arial", Font.PLAIN, 14));
        searchField.setPreferredSize(new Dimension(300, 40));
        searchField.setToolTipText(
                "Cari nama pelanggan atau makanan"
        );

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {
                    public void insertUpdate(DocumentEvent e) {
                        filterOrders();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        filterOrders();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        filterOrders();
                    }
                }
        );

        JPanel searchWrap = new JPanel(
                new BorderLayout(8, 0)
        );
        searchWrap.setOpaque(false);
        searchWrap.add(new JLabel("Cari:"), BorderLayout.WEST);
        searchWrap.add(searchField, BorderLayout.CENTER);

        JButton add = button("＋ Tambah Pesanan", TEAL);

        add.addActionListener(e -> {
            clearForm();
            cards.show(pages, "FORM");
        });

        tools.add(searchWrap, BorderLayout.CENTER);
        tools.add(add, BorderLayout.EAST);

        String[] cols = {
                "ID", "Pelanggan", "Makanan",
                "Harga", "Jumlah", "Total", "Waktu"
        };

        orderModel = readonlyModel(cols);
        orderTable = new JTable(orderModel);
        styleTable(orderTable);

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(orderModel);

        orderTable.setRowSorter(sorter);

        JScrollPane scroll = new JScrollPane(orderTable);
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = card();
        tableCard.setLayout(new BorderLayout());
        tableCard.add(scroll);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 9, 0)
        );
        actions.setOpaque(false);

        JButton edit = button(
                "Edit", new Color(37, 99, 235)
        );

        JButton delete = button(
                "Hapus", new Color(220, 38, 38)
        );

        edit.addActionListener(e -> editSelected());
        delete.addActionListener(e -> deleteSelected());

        actions.add(edit);
        actions.add(delete);

        body.add(tools, BorderLayout.NORTH);
        body.add(tableCard, BorderLayout.CENTER);
        body.add(actions, BorderLayout.SOUTH);

        p.add(body, BorderLayout.CENTER);

        return p;
    }

    private JPanel createFormPage() {
        JPanel p = page();

        p.add(heading(
                "Form Pemesanan",
                "Isi informasi pelanggan dan pesanan makanan."
        ), BorderLayout.NORTH);

        JPanel c = card();
        c.setLayout(new BoxLayout(c, BoxLayout.Y_AXIS));

        customerField = new JTextField();
        foodField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();

        c.add(input("Nama Pelanggan", customerField));
        c.add(Box.createVerticalStrut(15));

        c.add(input("Nama Makanan", foodField));
        c.add(Box.createVerticalStrut(15));

        c.add(input("Harga per Porsi (Rp)", priceField));
        c.add(Box.createVerticalStrut(15));

        c.add(input("Jumlah Pesanan", quantityField));
        c.add(Box.createVerticalStrut(22));

        JPanel row = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 9, 0)
        );
        row.setOpaque(false);
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton save = button("Simpan Pesanan", TEAL);
        JButton reset = button(
                "Kosongkan", new Color(100, 116, 139)
        );

        save.addActionListener(e -> saveOrder());
        reset.addActionListener(e -> clearForm());

        row.add(save);
        row.add(reset);

        c.add(row);

        p.add(c, BorderLayout.CENTER);

        return p;
    }

    private JPanel createHistoryPage() {
        JPanel p = page();

        p.add(heading(
                "Riwayat Aktivitas",
                "Catatan perubahan data pesanan."
        ), BorderLayout.NORTH);

        String[] cols = {
                "Waktu", "Aktivitas", "ID Pesanan", "Ringkasan"
        };

        historyModel = readonlyModel(cols);

        JTable table = new JTable(historyModel);
        styleTable(table);

        JScrollPane scroll = new JScrollPane(table);
        scroll.getViewport().setBackground(Color.WHITE);

        JPanel c = card();
        c.setLayout(new BorderLayout());
        c.add(scroll);

        p.add(c, BorderLayout.CENTER);

        return p;
    }

    private JPanel page() {
        JPanel p = new JPanel(
                new BorderLayout(0, 24)
        );

        p.setBackground(BG);
        p.setBorder(
                BorderFactory.createEmptyBorder(30, 34, 30, 34)
        );

        return p;
    }

    private JPanel heading(String title, String subtitle) {
        JPanel h = new JPanel();
        h.setOpaque(false);
        h.setLayout(new BoxLayout(h, BoxLayout.Y_AXIS));

        JLabel t = new JLabel(title);
        t.setFont(new Font("Arial", Font.BOLD, 27));
        t.setForeground(NAVY);

        JLabel s = new JLabel(subtitle);
        s.setFont(new Font("Arial", Font.PLAIN, 13));
        s.setForeground(INK);

        h.add(t);
        h.add(Box.createVerticalStrut(7));
        h.add(s);

        return h;
    }

    private JPanel card() {
        JPanel c = new JPanel();

        c.setBackground(Color.WHITE);
        c.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)
                        ),
                        BorderFactory.createEmptyBorder(
                                23, 26, 23, 26
                        )
                )
        );

        return c;
    }

    private JPanel input(String label, JTextField field) {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel l = new JLabel(label);
        l.setFont(new Font("Arial", Font.BOLD, 13));
        l.setForeground(INK);

        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 40)
        );
        field.setPreferredSize(new Dimension(400, 40));

        p.add(l);
        p.add(Box.createVerticalStrut(7));
        p.add(field);

        return p;
    }

    private JButton button(String text, Color color) {
        JButton b = new JButton(text);

        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        b.setPreferredSize(new Dimension(155, 40));

        return b;
    }

    private DefaultTableModel readonlyModel(String[] columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
    }

    private void styleTable(JTable table) {
        table.setRowHeight(38);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(INK);
        table.setSelectionBackground(
                new Color(204, 251, 241)
        );
        table.setSelectionForeground(NAVY);
        table.setGridColor(new Color(226, 232, 240));
        table.setShowVerticalLines(false);

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );
        table.getTableHeader().setPreferredSize(
                new Dimension(0, 40)
        );
    }

    private void saveOrder() {
        String customer = customerField.getText().trim();
        String food = foodField.getText().trim();

        try {
            int price = Integer.parseInt(
                    priceField.getText().trim()
            );

            int quantity = Integer.parseInt(
                    quantityField.getText().trim()
            );

            if (editingId < 0) {
                service.addOrder(
                        customer, food, price, quantity
                );
            } else {
                service.updateOrder(
                        editingId, customer, food, price, quantity
                );
            }

            clearForm();
            refreshAll();
            cards.show(pages, "ORDERS");

            JOptionPane.showMessageDialog(
                    this,
                    "Data pesanan berhasil disimpan.",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {
            warn("Harga dan jumlah harus berupa angka bulat.");
        } catch (ArithmeticException ex) {
            warn("Total harga terlalu besar.");
        } catch (IllegalArgumentException ex) {
            warn(ex.getMessage());
        } catch (IOException ex) {
            warn("Gagal menyimpan file: " + ex.getMessage());
        }
    }

    private void editSelected() {
        int selected = orderTable.getSelectedRow();

        if (selected < 0) {
            warn("Pilih pesanan yang ingin diedit.");
            return;
        }

        int row = orderTable.convertRowIndexToModel(selected);
        int id = (Integer) orderModel.getValueAt(row, 0);

        Order o = service.findById(id);

        if (o == null) return;

        editingId = id;

        customerField.setText(o.getCustomer());
        foodField.setText(o.getFood());
        priceField.setText(Integer.toString(o.getPrice()));
        quantityField.setText(
                Integer.toString(o.getQuantity())
        );

        cards.show(pages, "FORM");
    }

    private void deleteSelected() {
        int selected = orderTable.getSelectedRow();

        if (selected < 0) {
            warn("Pilih pesanan yang ingin dihapus.");
            return;
        }

        int row = orderTable.convertRowIndexToModel(selected);
        int id = (Integer) orderModel.getValueAt(row, 0);

        Order o = service.findById(id);

        if (o == null) return;

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Hapus pesanan " + o.getFood()
                        + " milik " + o.getCustomer() + "?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            service.deleteOrder(id);
            refreshAll();

            JOptionPane.showMessageDialog(
                    this,
                    "Pesanan berhasil dihapus."
            );

        } catch (IOException ex) {
            warn("Gagal menghapus data: " + ex.getMessage());
        }
    }

    private void clearForm() {
        editingId = -1;

        if (customerField != null) customerField.setText("");
        if (foodField != null) foodField.setText("");
        if (priceField != null) priceField.setText("");
        if (quantityField != null) quantityField.setText("");
    }

    private void filterOrders() {
        if (orderTable == null) return;

        String q = searchField.getText().trim();

        TableRowSorter<?> sorter =
                (TableRowSorter<?>) orderTable.getRowSorter();

        sorter.setRowFilter(
                q.isEmpty()
                        ? null
                        : RowFilter.regexFilter(
                        "(?i)" +
                                java.util.regex.Pattern.quote(q),
                        1, 2
                )
        );
    }

    private void refreshAll() {
        if (service == null) return;

        orderModel.setRowCount(0);

        for (Order o : service.getOrders()) {
            orderModel.addRow(new Object[]{
                    o.getId(),
                    o.getCustomer(),
                    o.getFood(),
                    rupiah(o.getPrice()),
                    o.getQuantity(),
                    rupiah(o.getTotal()),
                    o.getTime().format(
                            java.time.format.DateTimeFormatter.ofPattern(
                                    "dd MMM yyyy, HH:mm"
                            )
                    )
            });
        }

        historyModel.setRowCount(0);

        for (History h : service.getHistories()) {
            historyModel.addRow(new Object[]{
                    h.getTime().format(
                            java.time.format.DateTimeFormatter.ofPattern(
                                    "dd MMM yyyy, HH:mm"
                            )
                    ),
                    h.getAction(),
                    h.getOrderId(),
                    h.getSummary()
            });
        }

        dashboardOrders.setText(
                Integer.toString(service.getOrders().size())
        );

        long revenue = service.getOrders()
                .stream()
                .mapToLong(Order::getTotal)
                .sum();

        dashboardRevenue.setText(rupiah(revenue));

        dashboardHistory.setText(
                Integer.toString(service.getHistories().size())
        );
    }

    private String rupiah(long value) {
        return "Rp" + String.format(
                Locale.forLanguageTag("id-ID"),
                "%,d", value
        ).replace(',', '.');
    }

    private void warn(String message) {
        JOptionPane.showMessageDialog(
                this,
                message,
                "Periksa Input",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FoodOrderApp app = new FoodOrderApp();
            app.setVisible(true);
        });
    }
}
