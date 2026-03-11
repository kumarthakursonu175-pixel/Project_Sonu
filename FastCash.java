package bank.management.system;

import com.sun.tools.javac.Main;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener {
    JButton b1,b2,b3,b4,b5,b6,b7;
    String pin;
    FastCash(String pin) {
        this.pin = pin;
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1300,700,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1300,700);
        add(l3);

        JLabel label= new JLabel("SELECT WITHDRAWL AMOUNT");
        label.setBounds(365,140,700,35);
        label.setForeground(Color.white);
        label.setFont(new Font("System",Font.BOLD,20));
        l3.add(label);

        b1 = new JButton("Rs. 100");
        b1.setForeground(Color.white);
        b1.setBackground(new Color(14, 151, 165));
        b1.setBounds(345,225,140,32);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("Rs. 500");
        b2.setForeground(Color.white);
        b2.setBackground(new Color(14, 151, 165));
        b2.setBounds(565,225,148,32);
        b2.addActionListener(this);
        l3.add(b2);

        b3 = new JButton("Rs. 1000");
        b3.setForeground(Color.white);
        b3.setBackground(new Color(14, 151, 165));
        b3.setBounds(345,270,140,32);
        b3.addActionListener(this);
        l3.add(b3);

        b4 = new JButton("Rs. 2000");
        b4.setForeground(Color.white);
        b4.setBackground(new Color(14, 151, 165));
        b4.setBounds(565,270,148,32);
        b4.addActionListener(this);
        l3.add(b4);

        b5 = new JButton("Rs. 5000");
        b5.setForeground(Color.white);
        b5.setBackground(new Color(14, 151, 165));
        b5.setBounds(344,310,140,32);
        b5.addActionListener(this);
        l3.add(b5);

        b6 = new JButton("Rs. 10000");
        b6.setForeground(Color.white);
        b6.setBackground(new Color(14, 151, 165));
        b6.setBounds(565,310,151,30);
        b6.addActionListener(this);
        l3.add(b6);

        b7 = new JButton("BACK");
        b7.setForeground(Color.WHITE);
        b7.setBackground(new Color(14, 151, 165));
        b7.setBounds(565,348,151,32);
        b7.addActionListener(this);
        l3.add(b7);


        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b7){
            setVisible(false);
            new main_Class(pin);
        }else{
            String amount = ((JButton)e.getSource()).getText().substring(4); // beginIndex:4 that means Rs. and space
            Con c = new Con();
            Date date = new Date();
            try {
                ResultSet resultSet = c.statement.executeQuery("select * from bank where pin ='"+pin+"'");
                int balance = 0;
                while(resultSet.next()){
                   if(resultSet.getString("type").equals("Deposit")) {
                       balance += Integer.parseInt(resultSet.getString("amount"));
                   }else {
                       balance -= Integer.parseInt(resultSet.getString("amount"));
                   }
                }String num ="17";

                if (e.getSource() != b7 && balance < Integer.parseInt(amount)) {
                   JOptionPane.showMessageDialog(null,"Insufficient Balance");
                   return;
                }

                c.statement.executeUpdate("Insert into bank values('"+pin+"','"+date+"', 'withdrawl','"+amount+"')");
                JOptionPane.showMessageDialog(null,"Rs. "+amount+" Debited Successfully");

            }catch(Exception E){
                E.printStackTrace();
            }
            setVisible(false);
            new main_Class(pin);

        }

    }

    static void main(String[] args) {
        new FastCash("");

    }
}
