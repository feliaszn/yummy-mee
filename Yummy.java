
/*
 * DFDS 2553 Assignment 2 S1G1
 * Matric numbers:
 *   1. FITRIANA FELIA KHALISA BINTI ZAILANI (D032510384)
 *   2. NURUL 'AIN SYUHAIDAH BINTI RAMLI (D032510166)
 *
 */
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

public class Yummy extends JFrame
        implements ListSelectionListener, ItemListener, ActionListener {

    // ===== Shared component names (do NOT rename, Person B uses these) =====
    private String[] menu = {
            "Mee Bandung Muar 6.00",
            "Mee Rebus Kambing 6.50",
            "Mee Goreng Daging 5.50",
            "Mee Wantan Special 6.00",
            "Mee Sup Ayam 5.00"
    };

    private JList<String> lstItem;

    private JRadioButton rbOne, rbTwo, rbThree, rbFour, rbFive,
            rbSix, rbSeven, rbEight, rbNine;

    private JTextField tfPrice, tfQty;
    private JButton btnCalculate;
    private JLabel lblTotal;

    public Yummy() {
        super("My Yummy Mee");
        setLayout(new BorderLayout(5, 5));

        // ---------- pnlMenuItem (left) ----------
        JPanel pnlMenuItem = new JPanel(new BorderLayout());
        pnlMenuItem.setBorder(new TitledBorder("Item"));

        lstItem = new JList<String>(menu);
        lstItem.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        lstItem.setFont(new Font("SansSerif", Font.BOLD, 13));
        lstItem.addListSelectionListener(this);
        pnlMenuItem.add(lstItem, BorderLayout.NORTH);

        // ---------- pnlQuantity (right, top) ----------
        JPanel pnlQuantity = new JPanel(new GridLayout(3, 3));
        pnlQuantity.setBorder(new TitledBorder("Quantity"));

        rbOne = new JRadioButton("1");
        rbTwo = new JRadioButton("2");
        rbThree = new JRadioButton("3");
        rbFour = new JRadioButton("4");
        rbFive = new JRadioButton("5");
        rbSix = new JRadioButton("6");
        rbSeven = new JRadioButton("7");
        rbEight = new JRadioButton("8");
        rbNine = new JRadioButton("9");

        JRadioButton[] radios = { rbOne, rbTwo, rbThree, rbFour, rbFive,
                rbSix, rbSeven, rbEight, rbNine };
        ButtonGroup group = new ButtonGroup();
        for (JRadioButton rb : radios) {
            group.add(rb); // only one can be selected
            rb.addItemListener(this);
            pnlQuantity.add(rb);
        }

        // ---------- pnlCalculate (right, bottom) ----------
        JPanel pnlCalculate = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pnlCalculate.setBorder(new TitledBorder("Calculate Total Price"));

        tfPrice = new JTextField("Price", 5);
        tfQty = new JTextField("Quantity", 6);
        tfPrice.setEditable(false);
        tfQty.setEditable(false);

        btnCalculate = new JButton("Calculate");
        btnCalculate.addActionListener(this);

        lblTotal = new JLabel("Total");

        pnlCalculate.add(tfPrice);
        pnlCalculate.add(new JLabel("*"));
        pnlCalculate.add(tfQty);
        pnlCalculate.add(new JLabel("="));
        pnlCalculate.add(btnCalculate);
        pnlCalculate.add(new JLabel("RM"));
        pnlCalculate.add(lblTotal);

        // ---------- put everything in the frame ----------
        JPanel pnlRight = new JPanel(new BorderLayout(5, 5));
        pnlRight.add(pnlQuantity, BorderLayout.CENTER);
        pnlRight.add(pnlCalculate, BorderLayout.SOUTH);

        add(pnlMenuItem, BorderLayout.WEST);
        add(pnlRight, BorderLayout.CENTER);

        setSize(600, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Yummy();
    }

    // Show the price of the selected mee in tfPrice
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting()) {
            return;
        }
        switch (lstItem.getSelectedIndex()) {
            case 0:
                tfPrice.setText("6.00");
                break;
            case 1:
                tfPrice.setText("6.50");
                break;
            case 2:
                tfPrice.setText("5.50");
                break;
            case 3:
                tfPrice.setText("6.00");
                break;
            case 4:
                tfPrice.setText("5.00");
                break;
            default:
                tfPrice.setText("Price");
        }
    }

    // Show the selected quantity in tfQty
    public void itemStateChanged(ItemEvent e) {
        if (e.getStateChange() == ItemEvent.DESELECTED) {
            return;
        }
        Object source = e.getSource();
        if (source == rbOne) {
            tfQty.setText("1");
        } 
        else if (source == rbTwo) {
            tfQty.setText("2");
        } 
        else if (source == rbThree) {
            tfQty.setText("3");
        }
        else if (source == rbFour) {
            tfQty.setText("4");
        } 
        else if (source == rbFive) {
            tfQty.setText("5");
        } 
        else if (source == rbSix) {
            tfQty.setText("6");
        } 
        else if (source == rbSeven) {
            tfQty.setText("7");
        } 
        else if (source == rbEight) {
            tfQty.setText("8");
        } 
        else if (source == rbNine) {
            tfQty.setText("9");
        }
    }

    // Calculate price * quantity and show it in lblTotal
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() != btnCalculate) {
            return;
        }
        try {
            double price = Double.parseDouble(tfPrice.getText().trim());
            int quantity = Integer.parseInt(tfQty.getText().trim());
            double total = price * quantity;
            lblTotal.setText(String.format("%.2f", total));
        } catch (NumberFormatException ex) {
            lblTotal.setText("0.00");
            JOptionPane.showMessageDialog(this, "Please select an item and quantity first.", "Missing Selection", JOptionPane.ERROR_MESSAGE);
        }
    }
}