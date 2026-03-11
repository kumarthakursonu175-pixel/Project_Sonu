package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {
    String pin;
    JLabel l1,l2,l3,l4,l5,l6,l7;
    JLabel label2;
    JButton b1;
    BalanceEnquiry(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1300,700,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1300,700);
        add(l3);

        JLabel label1 = new JLabel("Your Current Balance is Rs ");
        label1.setForeground(Color.white);
        label1.setFont(new Font("System",Font.BOLD,15));
        label1.setBounds(350,140,350,30);
        l3.add(label1);

        label2 = new JLabel();
        label2.setForeground(Color.white);
        label2.setFont(new Font("System",Font.BOLD,15));
        label2.setBounds(350,180,370,30);
        l3.add(label2);

        b1 = new JButton("Back");
        b1.setBounds(565,345,145,30);
        b1.setBackground(new Color(14, 151, 165));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        l3.add(b1);

        int balance = 0;
        try {
            Con c = new Con();
            ResultSet resultSet = c.statement.executeQuery("select * from bank where pin = '"+pin+"'");
            while (resultSet.next()) {
                if (resultSet.getString("type").equals("Deposit")) {
                    balance += Integer.parseInt(resultSet.getString("amount"));
                }else {
                    balance -= Integer.parseInt(resultSet.getString("amount"));
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        label2.setText(""+balance);

        setLayout(null); // A/c to me layout  build krna hai.
        setSize(1550,1080); // size of frame.
        setLocation(0,0);     // location of frame full screen(0,0).
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_Class(pin);
    }

    static void main(String[] args) {
        new BalanceEnquiry("");

    }
}
