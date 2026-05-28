package BankingSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;

public class GUI extends JFrame {

    private static final long serialVersionUID = 1L;

    private LinkedList<Account> accounts;
    private Transaction transaction = new Transaction();

    private JTextField depFrom = new JTextField();
    private JTextField depAmount = new JTextField();
    private JButton depositButton = new JButton("Deposit");

    private JTextField wFrom = new JTextField();
    private JTextField wAmount = new JTextField();
    private JButton withdrawButton = new JButton("Withdraw");

    private JTextField tFrom = new JTextField();
    private JTextField tTo = new JTextField();
    private JTextField tAmount = new JTextField();
    private JButton transferButton = new JButton("Transfer");

    private JButton showAll = new JButton("Show All Accounts");
    private JTextArea output = new JTextArea();

    public GUI(LinkedList<Account> accList) {

        super("Bank System GUI");

        accounts = accList;

        setSize(820, 650);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Bank Management System");
        title.setBounds(250, 10, 400, 30);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title);

        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JScrollPane sp = new JScrollPane(output);
        sp.setBounds(20, 60, 760, 180);
        add(sp);

        showAll.setBounds(310, 250, 180, 30);
        styleButton(showAll);
        add(showAll);

        // ---------------- DEPOSIT ----------------
        addLabel("Deposit", 20, 300);
        addField("From:", depFrom, 20, 330);
        addField("Amount:", depAmount, 160, 330);

        depositButton.setBounds(320, 330, 120, 25);
        styleButton(depositButton);
        add(depositButton);

        // ---------------- WITHDRAW ----------------
        addLabel("Withdraw", 20, 400);
        addField("From:", wFrom, 20, 430);
        addField("Amount:", wAmount, 160, 430);

        withdrawButton.setBounds(320, 430, 120, 25);
        styleButton(withdrawButton);
        add(withdrawButton);

        // ---------------- TRANSFER ----------------
        addLabel("Transfer", 20, 500);
        addField("From:", tFrom, 20, 530);
        addField("To:", tTo, 160, 530);
        addField("Amount:", tAmount, 300, 530);

        transferButton.setBounds(450, 530, 120, 25);
        styleButton(transferButton);
        add(transferButton);

        Handler handler = new Handler();

        showAll.addActionListener(handler);
        depositButton.addActionListener(handler);
        withdrawButton.addActionListener(handler);
        transferButton.addActionListener(handler);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------------- REFRESH ----------------
    private void refresh() {

        output.setText("");

        for (Account a : accounts) {
            output.append(
                "Name: " + a.getFirstName() + " " + a.getLastName() +
                "\nAcc No: " + a.getAccountNumber() +
                "\nBalance: " + a.getBalance() +
                "\n-----------------------------\n"
            );
        }
    }

    // ---------------- UI HELPERS ----------------
    private void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 150, 20);
        l.setFont(new Font("Arial", Font.BOLD, 14));
        add(l);
    }

    private void addField(String label, JTextField field, int x, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(x, y, 60, 20);
        add(l);

        field.setBounds(x + 60, y, 80, 25);
        add(field);
    }

    private void styleButton(JButton b) {
        b.setBackground(new Color(70, 130, 180));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
    }

    // ---------------- ACTION HANDLER ----------------
    private class Handler implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            try {

                // SHOW ALL
                if (e.getSource() == showAll) {
                    refresh();
                }

                // DEPOSIT
                if (e.getSource() == depositButton) {

                    int acc = Integer.parseInt(depFrom.getText());
                    int amt = Integer.parseInt(depAmount.getText());

                    boolean found = false;

                    for (Account a : accounts) {
                        if (a.getAccountNumber() == acc) {
                            a.deposit(amt);
                            JOptionPane.showMessageDialog(null, "Deposit Successful!");
                            refresh();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        JOptionPane.showMessageDialog(null, "Account Not Found!");
                }

                // WITHDRAW
                if (e.getSource() == withdrawButton) {

                    int acc = Integer.parseInt(wFrom.getText());
                    int amt = Integer.parseInt(wAmount.getText());

                    boolean found = false;

                    for (Account a : accounts) {
                        if (a.getAccountNumber() == acc) {
                            a.withdraw(amt);
                            JOptionPane.showMessageDialog(null, "Withdraw Successful!");
                            refresh();
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        JOptionPane.showMessageDialog(null, "Account Not Found!");
                }

                // TRANSFER
                if (e.getSource() == transferButton) {

                    int from = Integer.parseInt(tFrom.getText());
                    int to = Integer.parseInt(tTo.getText());
                    int amt = Integer.parseInt(tAmount.getText());

                    Account a1 = null, a2 = null;

                    for (Account a : accounts) {
                        if (a.getAccountNumber() == from) a1 = a;
                        if (a.getAccountNumber() == to) a2 = a;
                    }

                    if (a1 != null && a2 != null) {
                        transaction.transfer(a1, a2, amt);
                        JOptionPane.showMessageDialog(null, "Transfer Successful!");
                        refresh();
                    } else {
                        JOptionPane.showMessageDialog(null, "Invalid Account Number!");
                    }
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid Input!");
            }
        }
    }
}