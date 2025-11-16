import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class LoginSignupForm extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;

    // Temporary database (stores username → password)
    HashMap<String, String> userDatabase = new HashMap<>();

    public LoginSignupForm() {
        setTitle("Login & Signup Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        // Create both screens
        mainPanel.add(loginPanel(), "login");
        mainPanel.add(signupPanel(), "signup");

        add(mainPanel);
        setVisible(true);
    }

    // LOGIN SCREEN
    JPanel loginPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Login");
        title.setBounds(160, 10, 200, 25);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 60, 100, 25);
        panel.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 60, 180, 25);
        panel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 100, 100, 25);
        panel.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 100, 180, 25);
        panel.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(150, 140, 100, 30);
        panel.add(loginBtn);

        JButton goSignup = new JButton("Create Account");
        goSignup.setBounds(120, 180, 150, 25);
        panel.add(goSignup);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = String.valueOf(passField.getPassword());

            if (userDatabase.containsKey(user) && userDatabase.get(user).equals(pass)) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password!");
            }
        });

        goSignup.addActionListener(e -> cardLayout.show(mainPanel, "signup"));

        return panel;
    }

    // SIGNUP SCREEN
    JPanel signupPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Sign Up");
        title.setBounds(150, 10, 200, 25);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title);

        JLabel userLabel = new JLabel("New Username:");
        userLabel.setBounds(50, 60, 120, 25);
        panel.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(170, 60, 180, 25);
        panel.add(userField);

        JLabel passLabel = new JLabel("New Password:");
        passLabel.setBounds(50, 100, 120, 25);
        panel.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(170, 100, 180, 25);
        panel.add(passField);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(150, 140, 100, 30);
        panel.add(signupBtn);

        JButton goLogin = new JButton("Back to Login");
        goLogin.setBounds(130, 180, 140, 25);
        panel.add(goLogin);

        signupBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = String.valueOf(passField.getPassword());

            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            if (userDatabase.containsKey(user)) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
            } else {
                userDatabase.put(user, pass);
                JOptionPane.showMessageDialog(this, "Account Created Successfully!");
                cardLayout.show(mainPanel, "login");
            }
        });

        goLogin.addActionListener(e -> cardLayout.show(mainPanel, "login"));

        return panel;
    }

    public static void main(String[] args) {
        new LoginSignupForm();
    }
}
