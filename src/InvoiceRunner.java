import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;

public class InvoiceRunner {
    private String addressText;
    private String newItemName;
    private double newItemPrice;
    private int newItemQuantity;
    private Invoice invoice = new Invoice(
            new Address(""),
            new ArrayList<>()
    );

    public InvoiceRunner() {
        JFrame frame = new JFrame("Invoice");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // getting inputs
        JTextArea addressArea = new JTextArea("Add address here", 3, 15);
        addressArea.setBackground(Color.WHITE);
        addressArea.setForeground(Color.BLACK);
        addressArea.setCaretColor(Color.BLUE);
        JTextField itemName = new JTextField("Add item name here",20);
        JTextField itemPrice = new JTextField("Add item price here",20);
        JTextField itemQuantity = new JTextField("Add item quantity here", 20);

        // invoice, clear, quit
        JButton submitAddressButton = new JButton("Submit Address");
        JButton submitItemButton = new JButton("Submit New Item");
        JButton submitInvoiceButton = new JButton("Submit Invoice");

        submitAddressButton.addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e) {
               if (addressArea.getText().equals("")) {
                   JOptionPane.showMessageDialog(frame, "Please fill the address field before continuing.");
               }
               else {
                   addressText = addressArea.getText();
                   Address address = new Address(addressText);
                   invoice.setAddress(address);
                   addressArea.setText("Add address here");
                   JOptionPane.showMessageDialog(frame, "Address added successfully.");
               }
           }
       });

        submitItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (itemName.getText().isEmpty() || itemPrice.getText().isEmpty() || itemQuantity.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Please fill the item fields before continuing.");
                    return;
                }

                try {
                    newItemPrice = Double.parseDouble(itemPrice.getText());
                    if (newItemPrice <= 0) {
                        JOptionPane.showMessageDialog(frame, "Price must be greater than 0.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid item price.");
                    return;
                }

                try {
                    newItemQuantity = Integer.parseInt(itemQuantity.getText());
                    if (newItemQuantity <= 0) {
                        JOptionPane.showMessageDialog(frame, "Quantity must be greater than 0.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid item quantity.");
                    return;
                }

                newItemName = itemName.getText();
                Item newItem = new Item(newItemPrice, newItemName);
                InvoiceLine newLine = new InvoiceLine(newItem, newItemQuantity);

                invoice.addInvoiceLine(newLine);

                // Clear fields
                itemName.setText("Add item name here");
                itemPrice.setText("Add item price here");
                itemQuantity.setText("Add item quantity here");
                JOptionPane.showMessageDialog(frame, "Item added successfully.");
            }
        });


        // actual invoice
        JPanel invoicePanel = new JPanel();
        JTextArea invoiceArea = new JTextArea("Invoice Area");
        StringBuilder sb = new StringBuilder();


        submitInvoiceButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (addressText == null || addressText.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Error: Please submit an address first.");
                    return;
                }

                if (invoice.getInvoiceLines().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Error: Please add at least one item to the invoice.");
                    return;
                }

                sb.setLength(0);
                sb.append("INVOICE\n");
                sb.append(addressText).append("\n");
                sb.append("===============================================================\n");

                sb.append(String.format("%-20s %10s %12s %12s\n", "Item", "Qty", "Price", "Total"));
                sb.append("---------------------------------------------------------------\n");

                for (InvoiceLine line : invoice.getInvoiceLines()) {
                    sb.append(String.format("%-20s %10d %14s %11s\n",
                            line.getItemUsed().getName(),
                            line.getQuantity(),
                            String.format("$%.2f", line.getItemUsed().getPrice()), // Format currency first
                            String.format("$%.2f", line.getSubTotal())));        // Then pad the whole thing
                }

                sb.append("===============================================================\n");

                sb.append(String.format("%-51s %s", "AMOUNT DUE:",
                        String.format("$%.2f", invoice.getTotalPrice())));

                invoiceArea.setText(sb.toString());
            }
        });
        invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 16));

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(addressArea);
        topPanel.add(itemName);
        topPanel.add(itemPrice);
        topPanel.add(itemQuantity);

        JScrollPane scrollPane = new JScrollPane(invoiceArea);
        invoiceArea.setEditable(false);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(submitAddressButton);
        buttonPanel.add(submitItemButton);
        buttonPanel.add(submitInvoiceButton);

        frame.setLayout(new BorderLayout(10, 10));
        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);


        Toolkit tk = Toolkit.getDefaultToolkit();

        Dimension screenSize = tk.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int frameWidth = (int) (screenWidth * 0.6);
        int frameHeight = (int) (screenHeight * 0.67);

        frame.setSize(frameWidth, frameHeight);
        frame.setLocationRelativeTo(null);

        frame.setVisible(true);

    }

    public static void main(String[] args) {
        InvoiceRunner runner = new InvoiceRunner();

    }
}
