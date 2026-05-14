package vehicleRentalManagementSystem;

import java.sql.*;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;
import java.awt.Color;

public class Adminlogin extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField user; // TextField for username
    private JPasswordField pass; // PasswordField for password

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Adminlogin frame = new Adminlogin();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Adminlogin() {
    	
    	setTitle("Vehicle Rental Management System"); // window title
    	
        // Set up the frame
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(44, 62, 80));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);
        
        // Label for Admin Login
        JLabel label1 = new JLabel("ADMIN LOGIN");
        label1.setForeground(Color.WHITE);
        label1.setBackground(Color.WHITE);
        label1.setBounds(10, 11, 414, 25);
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        label1.setFont(new Font("Segoe UI Black", Font.BOLD | Font.ITALIC, 20));
        contentPane.add(label1);
        
        // Label for Username
        JLabel lblNewLabel = new JLabel("Username");
        lblNewLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNewLabel.setForeground(Color.WHITE);
        lblNewLabel.setBounds(10, 61, 414, 14);
        contentPane.add(lblNewLabel);
        
        // Label for Password
        JLabel lblNewLabel_1 = new JLabel("Password");
        lblNewLabel_1.setForeground(Color.WHITE);
        lblNewLabel_1.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNewLabel_1.setBounds(10, 128, 414, 14);
        contentPane.add(lblNewLabel_1);
        
        // TextField for username input
        user = new JTextField();
        user.setBounds(10, 86, 414, 31);
        contentPane.add(user);
        user.setColumns(10);
        
        // Button for Login action
        JButton adminloginbttn = new JButton("Login");
        adminloginbttn.setBackground(new Color(0, 128, 0));
        adminloginbttn.setForeground(Color.WHITE);
        adminloginbttn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        adminloginbttn.addActionListener(e -> loginUser());
        adminloginbttn.setBounds(10, 216, 89, 23);
        contentPane.add(adminloginbttn);
        
        // PasswordField for password input
        pass = new JPasswordField();
        pass.setBounds(10, 153, 414, 31);
        contentPane.add(pass);
        
    }
        
        private void loginUser() {
            String username = user.getText().trim();
            String password = new String(pass.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in both fields.");
                return;
            }

            try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "jp09275348915");
                 PreparedStatement stmt = con.prepareStatement("SELECT * FROM adminlogin WHERE name=? AND password=?")) {
                 
                stmt.setString(1, username);
                stmt.setString(2, password);
                ResultSet rs = stmt.executeQuery();
                
                // Check if user exists
                if (rs.next()) {
                    String fullName = rs.getString("name"); // Assuming you have a 'fullname' column
                    JOptionPane.showMessageDialog(null, "Login Successfully");
                    Adminpage customer = new Adminpage(); // Pass the full name and user ID
                    customer.setVisible(true);
                    dispose(); // Close current frame
                } else {
                    JOptionPane.showMessageDialog(null, "Incorrect username or password");
                    user.setText("");
                    pass.setText("");
                }
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Database connection error: " + e.getMessage());
            }
        }
}
