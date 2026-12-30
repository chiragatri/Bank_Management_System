package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {

    JButton rs1, rs2, rs3, rs4, rs5, rs6, exit;
    String pinnumber;
    FastCash(String pinnumber) {
        this.pinnumber = pinnumber;
        //setTitle("TRANSACTION");
        setLayout(null);
        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("SELECT WITHDRAWL AMOUNT");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);  //adding text to the image,with the help of image.add(text) we are adding the text to the image not on a frame 

        rs1= new JButton("rs 100");
        rs1.setBounds(170, 415, 150, 30);
        rs1.addActionListener(this);    //adding action listener to the rs1 button so that when the user clicks on the rs1 button the actionPerformed method will be called and the rs1 window will be opened
        image.add(rs1);

        rs2 = new JButton("rs 500");
        rs2.setBounds(355, 415, 150, 30);
        rs2.addActionListener(this);  //adding action listener to the rs2 button so that when the user clicks on the rs2 button the actionPerformed method will be called and the rs2 window will be opened
        image.add(rs2);

        rs3 = new JButton("rs 1000");
        rs3.setBounds(170, 450, 150, 30);
        rs3.addActionListener(this);  //adding action listener to the rs3 button so that when the user clicks on the rs3 button the actionPerformed method will be called and the rs3 window will be opened
        image.add(rs3);

        rs4 = new JButton("rs 2000");
        rs4.setBounds(355, 450, 150, 30);
        rs4.addActionListener(this);  
        image.add(rs4);

        rs5 = new JButton("rs 5000");
        rs5.setBounds(170, 485, 150, 30);
        rs5.addActionListener(this);  
        image.add(rs5);

        rs6 = new JButton("rs 10000");
        rs6.setBounds(355, 485, 150, 30);
        rs6.addActionListener(this);  
        image.add(rs6);

        exit = new JButton("BACK");
        exit.setBounds(355, 520, 150, 30);
        exit.addActionListener(this);  //adding action listener to the exit button so that when the user clicks on the exit button the actionPerformed method will be called and the program will exit
        image.add(exit);

        setSize(900, 900);
        setLocation(300, 0);
        //setUndecorated(true);  //removes the title bar of the frame
        setVisible(true);
        //getContentPane().setBackground(Color.WHITE);
    }
public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit){
            setVisible(false);
            new transaction(pinnumber).setVisible(true);
        } else{
            String amount = ((JButton)ae.getSource()).getText().substring(3);  //getting the text of the button that was clicked and removing the "rs " from it by using substring(3) method and storing it in the amount variable
            conn c = new conn();
            try{
                
                String balance_query = "SELECT totalamount FROM bank " +"WHERE pin = '" + pinnumber +"' ORDER BY transaction_id DESC LIMIT 1";
                ResultSet rs = c.s.executeQuery(balance_query);
                int totalamount = 0;
                if (rs.next()) {
                   totalamount = rs.getInt("totalamount");
                }
                int newamount = Integer.parseInt(amount);
                if(ae.getSource()!=exit && totalamount < newamount){
                    JOptionPane.showMessageDialog(null, "Insufficient Balance");
                    return;
                }
                totalamount -= newamount;
                Date date = new Date();
                //String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawal', '"+amount+"')";
                String query = "INSERT INTO bank (pin, date, type, amount, totalamount) " +"VALUES ('" + pinnumber + "', '" + date + "', 'Withdrawal', '" + amount + "', " + totalamount + ")";

                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs. "+amount+" Debited Successfully");
                setVisible(false);
                new transaction(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
        }
        //setVisible(false);
        //new Login().setVisible(true);
    }
    public static void main(String[] args) {
        new FastCash("");
    }
    
}
