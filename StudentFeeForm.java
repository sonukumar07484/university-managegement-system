import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Statement;

public class StudentFeeForm extends JFrame implements ActionListener {
      JTextField CrollNumber;
      JComboBox courseBox,departmentBox,semesterBox;
      Choice choice;
      JLabel totalAmount;
      JButton pay,update,back;

    StudentFeeForm() {
        getContentPane().setBackground(new Color(210, 252, 251));
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/fee.png"));
        Image i2 = i1.getImage().getScaledInstance(500, 300, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(400, 50, 500, 300);
        add(img);

        JLabel roolNumber = new JLabel("dselect Roll number");
        roolNumber.setBounds(40, 60, 150, 20);
        roolNumber.setFont(new Font("Tahoma", Font.BOLD, 12));
        add(roolNumber);

        JTextField CrollNumber = new JTextField();
        CrollNumber.setBounds(200, 60, 150, 20);
        add(CrollNumber);

        try {
            conn c = new conn();
            ResultSet rs = (ResultSet) ((Statement) c.statement).executeQuery("select * from student");
            while (rs.next()) {
                choice.add(rs.getString("rollno"));


            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel name=new JLabel("Name");
        name.setBounds(40,100,150,20);
        add(name);

        JLabel textName=new JLabel();
        textName.setBounds(200,100,150,20);
        add(textName);


        JLabel fname = new JLabel("Father Name");
        fname.setBounds(40, 140, 150, 20);
        add(fname);


        JLabel textfName = new JLabel();
        textfName.setBounds(200, 140, 150, 20);
        add(textfName);

        try{
            conn c= new conn();
            String Q="select * from student where rollno ='"+CrollNumber.getSelectedText()+"'";
            ResultSet resultSet = (ResultSet) ((Statement) c.statement).executeQuery(Q);
            while(resultSet.next()){
            textName.setName(resultSet.getString("name"));
            textfName.setName(resultSet.getString("fname"));

          }

        }catch(Exception e){
            e.printStackTrace();
        }

         JLabel Qualification = new JLabel("Course");
        Qualification.setBounds(40, 180, 150, 20);
        Qualification.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(Qualification);

        String course[] = { "Btech", "BBA", "BCA", "BSC", "MSC", "MBA", "MCA", "MCom", "MA", "BA" };
        courseBox = new JComboBox(course);
        courseBox.setBounds(200, 180, 150, 20);
        courseBox.setBackground(Color.WHITE);
        add(courseBox);

        JLabel Department = new JLabel("Branch");
        Department.setBounds(40, 220, 150, 20);
      //  Department.setFont(new Font("serif", Font.BOLD, 16));
        add(Department);

        String department[] = { "Computer Science", "Electronics", "Mechanical", "Civil", "IT" };
        departmentBox = new JComboBox(department);
        departmentBox.setBounds(200, 220, 150, 20);
        departmentBox.setBackground(Color.WHITE);
        add(departmentBox);

        JLabel textsemester=new JLabel("Semester");
        textsemester.setBounds(40,260,150,20);
        add(textsemester);

        String semester[]={"semester1","semester2","semester3","semester4","semester5,semester6","semester7","semester8"};
        semesterBox=new JComboBox(semester);
        semesterBox.setBounds(200,260,150,20);
        add(semesterBox);

        JLabel total=new JLabel("Total Payble");
        total.setBounds(40,300,150,20);
        add(total);

        totalAmount=new JLabel();
        totalAmount.setBounds(200,300,150,20);
        add(totalAmount);

        update=new JButton("Upadte");
        update.setBounds(30,380,100,25);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(270, 380, 100, 25);
        back.addActionListener(this);
        add(back);

        pay = new JButton("Pay");
        pay.setBounds(150, 380, 100, 25);
        pay.addActionListener(this);
        add(pay);


        setSize(900, 500);
        setLocation(300, 100);
        setLayout(null);
        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==update){
            String course=(String) courseBox.getSelectedItem();
            String semester=(String) semesterBox.getSelectedItem();
            try{
                conn c=new conn();
                ResultSet resultSet = (ResultSet) ((Statement) c.statement).executeQuery("select * from fee where course='"+course+"'");
                while(resultSet.next()){
                    totalAmount.setText(resultSet.getString(semester));
                }

            }catch(Exception E){
                E.printStackTrace();
            }
        }else if(e.getSource()==pay){
            String rollno=CrollNumber.getSelectedText();
            String course=(String) semesterBox.getSelectedItem();
            String semester=(String) semesterBox.getSelectedItem();
            String branch=(String) departmentBox.getSelectedItem();
            String total=totalAmount.getText();

            try{
                conn c=new conn();
                String q="insert into feecollege values('"+rollno+"','"+course+"','"+branch+"','"+semester+"','"+total+"')";
                ((Statement) c.statement).executeQuery(q);
                JOptionPane.showMessageDialog(null,"fee Submitted successfully");

            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentFeeForm();
    }
}
