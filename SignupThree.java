package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {

    JRadioButton r1, r2, r3, r4 ;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    String formno;


    public SignupThree(String formno) {
        
        super();
        this.formno = formno;
        setTitle("NEW ACCOUNT APPLICATION FORM ");
        setLayout(null);
        // Constructor code here
        // You can add GUI components and logic for the third signup page
        JLabel l1 = new JLabel("Page 3: Account Details ");
        l1.setFont(new Font("Raleway", Font.BOLD, 22));
        l1.setBounds(280, 40, 400, 40);
        add(l1);

        JLabel type = new JLabel("Account Type: ");
        type.setFont(new Font("Raleway", Font.BOLD, 22));
        type.setBounds(100, 140, 200,30 );
        add(type);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Raleway", Font.BOLD, 16));
        r1.setBackground(Color.WHITE);
        r1.setBounds(100, 180, 150, 20);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Raleway", Font.BOLD, 16));
        r2.setBackground(Color.WHITE);
        r2.setBounds(350, 180, 250, 20);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Raleway", Font.BOLD, 16));
        r3.setBackground(Color.WHITE);
        r3.setBounds(100, 220, 250, 20);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Raleway", Font.BOLD, 16));
        r4.setBackground(Color.WHITE);
        r4.setBounds(350, 220, 250, 20);
        add(r4);

        ButtonGroup accountgrouptype  = new ButtonGroup(); //grouping the radio buttons so that only one can be selected at a time
        accountgrouptype.add(r1);
        accountgrouptype.add(r2);
        accountgrouptype.add(r3);
        accountgrouptype.add(r4);


        JLabel card = new JLabel("Card Number: ");
        card.setFont(new Font("Raleway", Font.BOLD, 22));
        card.setBounds(100, 300, 200, 30);
        add(card);

        JLabel number  = new JLabel("XXXX-XXXX-XXXX-4184");   //this is a placeholder for the card number, you can replace it with actual card number logic
        number.setFont(new Font("Raleway", Font.BOLD, 22));
        number.setBounds(330, 300, 300, 30);
        add(number);

        JLabel carddetail = new JLabel("Your 16 Digit Card Number");
        carddetail.setFont(new Font("Raleway", Font.BOLD, 12));
        carddetail.setBounds(100, 330, 300, 20);
        add(carddetail);

        JLabel pin = new JLabel("PIN: ");
        pin.setFont(new Font("Raleway", Font.BOLD, 22));
        pin.setBounds(100, 370, 200, 30);
        add(pin);

        JLabel pinNumber = new JLabel("XXXX");   //this is a placeholder for the PIN number, you can replace it with actual PIN number logic
        pinNumber.setFont(new Font("Raleway", Font.BOLD, 22));
        pinNumber.setBounds(330, 370, 300, 30);
        add(pinNumber);

        JLabel pindetail = new JLabel("Your 4 Digit PIN");
        pindetail.setFont(new Font("Raleway", Font.BOLD, 12));
        pindetail.setBounds(100, 400, 300, 20);
        add(pindetail);

        JLabel services = new JLabel("Services Required:");
        services.setFont(new Font("Raleway", Font.BOLD, 22));
        services.setBounds(100, 450, 400, 30);
        add(services);

        c1 = new JCheckBox("ATM Card");      //checkbox for ATM card service user fill the form if they want ATM card service
        c1.setFont(new Font("Raleway", Font.BOLD, 16));
        c1.setBackground(Color.WHITE);
        c1.setBounds(100, 500, 200, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");      //checkbox for Internet Banking service
        c2.setFont(new Font("Raleway", Font.BOLD, 16));
        c2.setBackground(Color.WHITE);
        c2.setBounds(350, 500, 200, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");     //checkbox for Mobile Banking service
        c3.setFont(new Font("Raleway", Font.BOLD, 16));
        c3.setBackground(Color.WHITE);
        c3.setBounds(100, 550, 200, 30);
        add(c3);

        c4 = new JCheckBox("Email Alerts & SMS Alerts");     //checkbox for Email Alerts & SMS Alerts service
        c4.setFont(new Font("Raleway", Font.BOLD, 16));
        c4.setBackground(Color.WHITE);
        c4.setBounds(350, 550, 200, 30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Raleway", Font.BOLD, 16));
        c5.setBackground(Color.WHITE);
        c5.setBounds(100, 600, 200, 30);
        add(c5);

        c6 = new JCheckBox("E-Statement");      //need to add a checkbox for E-Statement service
        c6.setFont(new Font("Raleway", Font.BOLD, 16));
        c6.setBackground(Color.WHITE);
        c6.setBounds(350, 600, 200, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge.");
        c7.setFont(new Font("Raleway", Font.BOLD, 12));
        c7.setBackground(Color.WHITE);
        c7.setBounds(100, 680, 600, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setFont(new Font("Raleway", Font.BOLD, 14));
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.setBounds(250, 720, 100, 30);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Raleway", Font.BOLD, 14));
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(420, 720, 100, 30);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(Color.WHITE);

        setSize(850, 800);
        setLocation(350, 10);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        // Handle button clicks here
        if (ae.getSource() == submit) {
            // Handle form submission
            // You can add logic to save the data to the database or perform other actions
            String accountType = null;
            if (r1.isSelected()) {
                accountType = "Saving Account";
            } else if (r2.isSelected()) {
                accountType = "Fixed Deposit Account";
            } else if (r3.isSelected()) {
                accountType = "Current Account";
            } else if (r4.isSelected()) {
                accountType = "Recurring Deposit Account";
            }

            Random random = new Random();
            String cardNumber = "" + Math.abs((random.nextLong() % 90000000L) + 5040936000000000L); // Generate a random 16-digit card number starting with 4
            String pinNumber = "" + Math.abs((random.nextLong() % 9000L) + 1000L); // Generate a random 4-digit PIN

            String facility = "";
            if (c1.isSelected()) {
                facility += "ATM Card, ";
            }
            if (c2.isSelected()) {
                facility += "Internet Banking, ";
            }
            if (c3.isSelected()) {
                facility += "Mobile Banking, ";
            }
            if (c4.isSelected()) {
                facility += "Email Alerts & SMS Alerts, ";
            }
            if (c5.isSelected()) {
                facility += "Cheque Book, ";
            }
            if (c6.isSelected()) {
                facility += "E-Statement, ";
            }

            try {
                if (accountType == null) {
                    JOptionPane.showMessageDialog(this, "Account Type is Required");
                } else if (!c1.isSelected()) {
                    JOptionPane.showMessageDialog(this,"Please select ATM Card service to continue.");
                }else if (!c7.isSelected()) {
                    JOptionPane.showMessageDialog(this, "Please accept the declaration to continue.");
                }else {
                    conn conn = new conn();
                    String query1 = "insert into signupthree values('"+formno+"', '"+accountType+"', '"+cardNumber+"', '"+pinNumber+"', '"+facility+"')";
                    String query2 = "insert into login values('"+formno+"', '"+cardNumber+"', '"+pinNumber+"')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null, "Card Number: " + cardNumber + "\nPIN: " + pinNumber);
                
                    setVisible(false);
                    new Deposit(pinNumber).setVisible(true); // Move to the Deposit page after successful submission

                }
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        else if (ae.getSource() == cancel) {
            setVisible(false);
            new Login().setVisible(true); // Go back to the login page on cancellation
            // You can add logic to go back to the previous page or exit the application
        }
    }
    public static void main(String[] args) {
        new SignupThree(""); // You can pass a form number here if needed
        // Create an instance of SignupThree
        // You can add further logic here to display the form or perform other actions
    }
    
}
