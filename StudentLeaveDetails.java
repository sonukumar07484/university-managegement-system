import java.awt.Color;
import java.awt.event.ActionEvent;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;

public class StudentLeaveDetails extends JFrame implements ActionListener {
    Choice choiceEmpID;
    JTable table;
    JButton search, cancel, print;
  
    StudentLeaveDetails(){
        getContentPane().setBackground(new Color(250, 172, 206));

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(180, 20, 150, 20);
        add(heading);

        Choice choiceEmpID = new Choice();

        try {
            conn c = new conn();
            ResultSet resultSet = (ResultSet) ((Statement) c.statement).executeQuery("select * from student");
            while (resultSet.next()) {
                choiceEmpID.add(resultSet.getString("rollno"));
            }
        } catch (Exception E) {
            E.printStackTrace();
        }

        JTable table = new JTable();
        try {
            conn c = new conn();
            ResultSet resultSet = (ResultSet) ((Statement) c.statement).executeQuery("select * from studentleave");

        } catch (Exception E) {
            E.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 100, 900, 600);
        add(scrollPane);

        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);

        cancel = new JButton("Cancel");
        cancel.setBounds(220, 70, 80, 20);
        cancel.addActionListener( this);
        add(cancel);

        setSize(900, 700);
        setLocation(300, 100);
        setLayout(null);
        setVisible(true);
    }
        public void actionPerformed(ActionEvent e){
            if (e.getSource() == search) {
                String q = "select * from studentleave where rollno ='" + choiceEmpID.getSelectedItem() + "'";
                try {
                    conn c = new conn();
                    ResultSet resultset = (ResultSet) ((Statement) c.statement).executeQuery(q);
                } catch (Exception E) {
                    E.printStackTrace();
                }

            } else if (e.getSource() == print) {
                try {
                    table.print();
                } catch (Exception E) {
                    E.printStackTrace();
                }
            } else {
                setVisible(false);
            }
            
    }
    public static void main(String[] args) {
        new StudentLeaveDetails();
    }
}
