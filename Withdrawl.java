package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.*;



public class Withdrawl extends JFrame implements ActionListener {
    // Class code here

    JTextField amount;
    JButton withdraw, back;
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

    Withdrawl(String pinnumber) {
        // Constructor code here
        this.pinnumber = pinnumber;
        setLayout(null);


        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Enter the amount you want to withdraw");
        text.setBounds(170, 300, 400, 20);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);

        amount = new JTextField();
        amount.setFont(new Font("Raleway", Font.BOLD, 22));
        amount.setBounds(170, 350, 320, 25);
        image.add(amount);

        withdraw = new JButton("Withdraw");
        withdraw.setBounds(355, 485, 150, 30);
        withdraw.addActionListener(this);
        image.add(withdraw);

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);








        setTitle("Withdrawl");
        setSize(900, 900);
        setLocation(300, 0);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        // Action handling code here
        if (ae.getSource() == withdraw) {
            String number = amount.getText();
            Date date = new Date(); // Get the current date
            if (number.equals("") || !number.matches("\\d+") || !isValidInteger(number)|| Integer.parseInt(number) <= 0) {
                JOptionPane.showMessageDialog(null, "Please enter the valid amount you want to withdraw");
            }else {
                try {
                    conn c = new conn();
                    String balance_query = "SELECT totalamount FROM bank " +"WHERE pin = '" + pinnumber +"' ORDER BY transaction_id DESC LIMIT 1";
                    ResultSet rs = c.s.executeQuery(balance_query);
                    int totalamount = 0;
                    if (rs.next()) {
                        totalamount = rs.getInt("totalamount");
                    }
                    int newamount = Integer.parseInt(number);// need to handle parseInt exception if number is not a valid integer
                    if (newamount > totalamount) {
                        JOptionPane.showMessageDialog(null, "Insufficient balance");
                        return;
                    }
                    totalamount -= newamount;
                    String query = "INSERT INTO bank (pin, date, type, amount, totalamount) " +"VALUES ('" + pinnumber + "', '" + date + "', 'Withdrawal', '" + number + "', " + totalamount + ")";
                    c.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null, "Rs. "+number+" Withdrawn Successfully");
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

    public static void main(String[] args) {
        new Withdrawl("");
    }
    
}