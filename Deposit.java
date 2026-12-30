package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;



public class Deposit extends JFrame implements ActionListener {
    // Class code here

    JTextField amount;
    JButton deposit, back;
    String pinnumber;

    public boolean isValidInteger(String str) {
        int integer_value;
        try {
            integer_value = Integer.parseInt(str);
            if (integer_value > 0) {
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    } 
    Deposit(String pinnumber) {
        // Constructor code here
        this.pinnumber = pinnumber;
        setLayout(null);


        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to deposit");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(170, 350, 320, 25);
        image.add(amount);

        deposit = new JButton("Deposit");
        deposit.setBounds(355, 485, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);








        setTitle("Deposit");
        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        // Action handling code here
        if (ae.getSource() == deposit) {
            String number = amount.getText();
            Date date = new Date(); // Get the current date
        
            if (number.equals("")|| !number.matches("\\d+") || !isValidInteger(number)) {
                JOptionPane.showMessageDialog(null, "Please enter the valid amount to deposit");
            } else {
                try {
                    conn c = new conn();
                    String balance_query = "SELECT totalamount FROM bank " +"WHERE pin = '" + pinnumber +"' ORDER BY transaction_id DESC LIMIT 1";
                    ResultSet rs = c.s.executeQuery(balance_query);
                    int totalamount = 0;
                     int newamount = Integer.parseInt(number);
                    if (rs.next()) {
                        totalamount = rs.getInt("totalamount");
                    }
                    totalamount += newamount;
                    //String query = "insert into bank values('" + pinnumber + "', '" + date + "', 'Deposit', '" + number + "', '" + totalamount + "')";
                    String query = "INSERT INTO bank (pin, date, type, amount, totalamount) " +"VALUES ('" + pinnumber + "', '" + date + "', 'Deposit', '" +number + "', " + totalamount + ")";
                    System.out.println(query); // Print the query for debugging
                    c.s.executeUpdate(query);

                    
                    JOptionPane.showMessageDialog(null, "Rs. " + number + " Deposited Successfully");
                    setVisible(false);
                    new transaction(pinnumber).setVisible(true);
                } catch (Exception e) {
                    System.out.println(e);
                }
             }
        } else if (ae.getSource() == back) {
                setVisible(false);
                new transaction(pinnumber).setVisible(true);
                // Handle back button logic here
            }
        }

        public static void main (String[]args){
            new Deposit("");
        }
}

