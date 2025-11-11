import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


import java.awt.Choice;
import java.awt.Color;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Statement;

public class StudentLeave extends JFrame implements ActionListener{
    Choice choiceRollNo,choTime,selDate;
    
    JButton submit,cancel;
  //  JDateChooser selDate;
    StudentLeave(){

        getContentPane().setBackground(new Color(210,232,252));

        JLabel heading = new JLabel("Apply Leave (Student)");
        heading.setBounds(40,50,300,30);
        heading.setFont(new Font("Tahoma",Font.BOLD, 20));
        add(heading);

        JLabel RollNoSE = new JLabel("Search by roll number");
        RollNoSE.setBounds(60, 100, 200, 20);
        RollNoSE.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(RollNoSE);

        choiceRollNo=new Choice();
        choiceRollNo.setBounds(60,130,200,20);
        add(choiceRollNo);


        try{
            conn c=new conn();
            ResultSet resultSet = (ResultSet) ((Statement) c.statement).executeQuery("select * from student"); 
            while(resultSet.next()){
                choiceRollNo.add(resultSet.getString("rollno"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel lbldate=new JLabel("Data");
        lbldate.setBounds(60,180,200,20);
        lbldate.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(lbldate);


     //   selDate=new JDateChooser();
     //  selDate.setBounds(60, 210, 200, 20);
     //   add(selDate);
     JLabel selDate = new JLabel("select Date");
     selDate.setBounds(60, 210, 200, 20);
     selDate.setFont(new Font("Tahoma", Font.PLAIN, 18));
     add(selDate);


        JLabel time = new JLabel("Time Duration");
        time.setBounds(60, 260, 200, 20);
        time.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(time);

        choTime=new Choice();
        choTime.setBounds(60,290,200,20);
        choTime.add("Half Day");
        choTime.add("full Day");
        add(choTime);

        JButton submit = new JButton("Submit");
        submit.setBounds(60,350,100,25);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);

        JButton cancel = new JButton("Cancel");
        cancel.setBounds(200, 350, 100, 25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.white);
        cancel.addActionListener(this);
        add(cancel);




        setSize(500,550);
        setLocation(550,100);
        setLayout(null);
        setVisible(true);
    }

   
    

    public void actionPerformed(ActionEvent e){
        
        if(e.getSource()==submit){
            String rollno=choiceRollNo.getSelectedItem();
          String Date=selDate.getSelectedItem();
          String time=choTime.getSelectedItem();

          String Q="insert into studentLeave values('"+rollno+"','"+Date+"','"+time+"')";
          try{
            conn c=new conn();
            ((Statement) c.statement).executeUpdate(Q);
            JOptionPane.showMessageDialog(null,"Leave Confirmed");
            setVisible(false);
          } catch(Exception E){
            E.printStackTrace();
          } 
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentLeave();
    }
}
