import java.sql.*;
import javax.swing.*;
import java.awt.*;

public class StudentRecord extends JFrame {
    JTextField roll = new JTextField(8);
    JTextField name = new JTextField(15);
    JTextField marks = new JTextField(8);
    JTextArea out = new JTextArea(8, 32);
    Connection con;

    StudentRecord() {
        super("Student Record Manager");
        setLayout(new FlowLayout());
        add(new JLabel("Roll:"));  add(roll);
        add(new JLabel("Name:"));  add(name);
        add(new JLabel("Marks:")); add(marks);
        JButton addBtn = new JButton("Add");
        JButton showBtn = new JButton("Show All");
        JButton clearBtn = new JButton("Clear");
        add(addBtn); add(showBtn); add(clearBtn);
        add(new JScrollPane(out));
        addBtn.addActionListener(e -> save());
        showBtn.addActionListener(e -> showAll());
        clearBtn.addActionListener(e -> {
            roll.setText(""); name.setText(""); marks.setText("");
        });
        setSize(400, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void connect() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/school", "root", "root");
    }

    void save() {
        try {
            if (con == null) connect();
            PreparedStatement ps = con.prepareStatement(
                "insert into student values(?,?,?)");
            ps.setInt(1, Integer.parseInt(roll.getText()));
            ps.setString(2, name.getText());
            ps.setInt(3, Integer.parseInt(marks.getText()));
            ps.executeUpdate();
            out.setText("Record saved.");
        } catch (Exception ex) {
            out.setText("Error: " + ex.getMessage());
        }
    }

    void showAll() {
        try {
            if (con == null) connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from student");
            String s = "Roll\tName\tMarks\n";
            while (rs.next())
                s += rs.getInt(1) + "\t" + rs.getString(2)
                   + "\t" + rs.getInt(3) + "\n";
            out.setText(s);
        } catch (Exception ex) {
            out.setText("Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentRecord();
    }
}
