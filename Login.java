
import java.util.*;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import javax.management.Query;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener{

    JTextField textFieldName;

    JPasswordField passwordField;

    JButton login,back;

    
    Login(){

        JLabel labelName=new JLabel("username");
        labelName.setBounds(40,20,100,20);
        add(labelName);

        textFieldName=new JTextField();
        textFieldName.setBounds(150,20,150,20);
        add(textFieldName);


        JLabel labelpass=new JLabel("password");
        labelpass.setBounds(40,70,100,20);
        add(labelpass);

        passwordField=new JPasswordField();
        passwordField.setBounds(150,70,150,20);
        add(passwordField);


        login=new JButton("login");
        login.setBounds(40,140,120,30);
        login.setBackground(Color.black);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

        back=new JButton("Back");
        back.setBounds(180,140,120,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/second.png"));
        Image i2 = i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(350, 20, 200, 200);
        add(img);


        setSize(600,300);
        setLocation(500,250);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==login){

            String username=textFieldName.getText();
            String password=passwordField.getName();

             String query ="select * from login where username='"+username+ "' and password='"+password+"'";
            
             try{
                conn c=new conn();
                PreparedStatement pstmt = c.c.prepareStatement(query);
                pstmt.setString(1, username);
                ResultSet resultSet = pstmt.executeQuery(query);
                if(resultSet.next()){
                    setVisible(false);
                    //nextclass
                    new main_class();
                }else{
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                    
                }
             }catch(Exception E){
                E.printStackTrace();
             }

        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new Login();
    }
}
