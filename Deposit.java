package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {  // class ko extent kiya Jframe se.
    String pin;
    TextField textField;          // textbox banane ke liye.

    JButton b1, b2;           // button banane ke liye

    Deposit(String pin) {
        this.pin = pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm2.png"));
        Image i2 = i1.getImage().getScaledInstance(1300,700,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel l3 = new JLabel(i3);
        l3.setBounds(0,0,1300,700);
        add(l3);

        JLabel label1 = new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        label1.setForeground(Color.white);
        label1.setFont(new Font("System",Font.BOLD,15));
        label1.setBounds(370,150,350,30);
        l3.add(label1);

        textField = new TextField();
        textField.setBackground(new Color(14, 151, 165));
        textField.setForeground(Color.WHITE);
        textField.setBounds(370,175,300,35);
        textField.setFont(new Font("Raleway",Font.BOLD,24));
        l3.add(textField);

        b1 = new JButton("DEPOSIT");
        b1.setBounds(565,305,150,30);
        b1.setBackground(new Color(14, 151, 165));
        b1.setForeground(Color.white);
        b1.addActionListener(this);
        l3.add(b1);

        b2 = new JButton("BACK");
        b2.setBounds(565,346,150,30);
        b2.setBackground(new Color(14, 151, 165));
        b2.setForeground(Color.white);
        b2.addActionListener(this);
        l3.add(b2);




        setLayout(null); // A/c to me layout  build krna hai.
        setSize(1550,1080); // size of frame.
        setLocation(0,0);     // location of frame full screen(0,0).
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            String amount = textField.getText();
            Date date = new Date();
            if (e.getSource()==b1){
                if (textField.getText().equals("")){
                    JOptionPane.showMessageDialog(null, "Please enter the amount you want to deposit");
                }else {
                    Con c = new Con();
                    c.statement.executeUpdate("insert into bank values ('"+pin+"','"+date+"','Deposit','"+amount+"')");
                    JOptionPane.showMessageDialog(null, "Rs, "+amount+" Deposited Successfully");
                    setVisible(false);
                    new main_Class(pin);
                }
            } else if (e.getSource()==b2) {
                setVisible(false);
                new main_Class(pin);


            }
        }catch (Exception E){
            E.printStackTrace();
        }

    }

    static void main(String[] args) {
        new Deposit("");

    }
}
