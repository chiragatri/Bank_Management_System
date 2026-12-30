package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener{
    // Class code here

    String pinnumber;
    JButton back;

    BalanceEnquiry(String pinnumber) {
        
        super();
        this.pinnumber = pinnumber;
        setLayout(null);
        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        

        back = new JButton("Back");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);



        conn c = new conn();
        int totalamount = 0;
        try{
            String balance_query = "SELECT totalamount FROM bank " +"WHERE pin = '" + pinnumber +"' ORDER BY transaction_id DESC LIMIT 1";
            ResultSet rs = c.s.executeQuery(balance_query);
            if (rs.next()) {
                totalamount = rs.getInt("totalamount");
            }
           
        }catch(Exception e){
            System.out.println(e);
        }      

        JLabel text = new JLabel("Your Current Account Balance is Rs. "+totalamount);
        text.setBounds(170, 300, 400, 30);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);



        setTitle("Balance Enquiry");
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);   //removes the title bar of the frame
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new transaction(pinnumber).setVisible(true);
    }

    public static void main(String[] args) {
        new BalanceEnquiry("");
    }
    
}
