package bank_management_system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class transaction extends JFrame implements ActionListener {

    JButton deposit, withdraw, fastcash, ministatement, pinchange, balanceenquiry, exit;
    String pinnumber;
    transaction(String pinnumber) {
        this.pinnumber = pinnumber;
        //setTitle("TRANSACTION");
        setLayout(null);
        ImageIcon i1 = new ImageIcon("icons/atm.jpg");
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);

        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(210, 300, 700, 35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);  //adding text to the image,with the help of image.add(text) we are adding the text to the image not on a frame 

        deposit = new JButton("Deposit");
        deposit.setBounds(170, 415, 150, 30);
        deposit.addActionListener(this);    //adding action listener to the deposit button so that when the user clicks on the deposit button the actionPerformed method will be called and the deposit window will be opened
        image.add(deposit);

        withdraw = new JButton("Cash Withdraw");
        withdraw.setBounds(355, 415, 150, 30);
        withdraw.addActionListener(this);  //adding action listener to the withdraw button so that when the user clicks on the withdraw button the actionPerformed method will be called and the withdraw window will be opened
        image.add(withdraw);

        fastcash = new JButton("Fast Cash");
        fastcash.setBounds(170, 450, 150, 30);
        fastcash.addActionListener(this);  //adding action listener to the fast cash button so that when the user clicks on the fast cash button the actionPerformed method will be called and the fast cash window will be opened
        image.add(fastcash);

        ministatement = new JButton("Mini Statement");
        ministatement.setBounds(355, 450, 150, 30);
        ministatement.addActionListener(this);  //adding action listener to the mini statement button so that when the user clicks on the mini statement button the actionPerformed method will be called and the mini statement window will be opened
        image.add(ministatement);

        pinchange = new JButton("Pin Change");
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.addActionListener(this);  //adding action listener to the pin change button so that when the user clicks on the pin change button the actionPerformed method will be called and the pin change window will be opened
        image.add(pinchange);

        balanceenquiry = new JButton("Balance Enquiry");
        balanceenquiry.setBounds(355, 485, 150, 30);
        balanceenquiry.addActionListener(this);  //adding action listener to the balance enquiry button so that when the user clicks on the balance enquiry button the actionPerformed method will be called and the balance enquiry window will be opened
        image.add(balanceenquiry);

        exit = new JButton("Exit");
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
            System.exit(0);
        } else if (ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        } else if (ae.getSource()==withdraw){
            setVisible(false);
            new Withdrawl(pinnumber).setVisible(true);
        }  else if (ae.getSource()==fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
        }else if (ae.getSource()==pinchange){
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
        }  else if (ae.getSource()==balanceenquiry){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
        }  else if (ae.getSource()==ministatement){
            new MiniStatement(pinnumber).setVisible(true);
        }
        //setVisible(false);
        //new Login().setVisible(true);
    }
    public static void main(String[] args) {
        new transaction("");
    }
    
}
