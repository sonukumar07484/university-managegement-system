import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Statement;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;

public class ExaminationDetails extends JFrame implements ActionListener{
    JTextField search;
    JButton result,back;
    JTable table;
    ExaminationDetails(){


        getContentPane().setBackground(new Color(241,252,210));

        JLabel heading=new JLabel("check Result");
        heading.setBounds(350,15,400,40);
        heading.setFont(new Font("Tahoma",Font.BOLD,24));
        add(heading);

        search=new JTextField();
        search.setBounds(80,90,200,30);
        search.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(search);

        result=new JButton("Result");
        result.setBounds(300,90,120,30);
        result.setForeground(Color.WHITE);
        result.addActionListener(this);
        add(result);

        back = new JButton("Back");
        back.setBounds(440, 90, 120, 30);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        table=new JTable();
        JScrollPane scrollPane=new JScrollPane();
        scrollPane.setBounds(0,130,1000,310);
        add(scrollPane);

        try{
            conn c=new conn();
         ResultSet resultset = (ResultSet) ((Statement) c.statement).executeQuery("select * from student");
         table.setModel(DbUtils.resultSetToTableModel(resultset));

        }catch(Exception e){
            e.printStackTrace();
        }

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e){
                int row=table.getSelectedRow();
                search.setText(table.getModel().getValueAt(row, 2).toString());
            }
        });

        setSize(1000,475);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){
        if(e.getSource()==result){
            setVisible(false);
            new Marks(search.getText()); 
        }else{
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new ExaminationDetails();
    }
}
