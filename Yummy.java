
/*
 * DFDS 2553 Assignment 2
 * Matric numbers:
 *   1. d032510384
 *   2. ____________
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

    // ===== PERSON B: write the 3 methods below =====

    // Show the price of the selected mee in tfPrice
    public void valueChanged(ListSelectionEvent e) {
        // TODO (Person B)
        // if (lstItem.getSelectedIndex() == 0) tfPrice.setText("6.00");
        // continue for index 1 to 4
    }

    // Show the selected quantity in tfQty
    public void itemStateChanged(ItemEvent e) {
        // TODO (Person B)
        // if (e.getSource() == rbOne) tfQty.setText("1");
        // continue for rbTwo to rbNine
    }

    // Calculate price * quantity and show it in lblTotal
    public void actionPerformed(ActionEvent e) {
        // TODO (Person B)
        // parse tfPrice and tfQty, multiply, show with 2 decimals
    }
}