import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Myproject {
    private static HashMap<String, User> registeredUsers = new HashMap<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("Paul Bank");
        frame.setSize(560, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        ImageIcon bgIcon = new ImageIcon("images/login2.png");
        Image img = bgIcon.getImage().getScaledInstance(frame.getWidth(), frame.getHeight(), Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setBounds(0, 0, frame.getWidth(), frame.getHeight());
        background.setLayout(null);

        JLabel welcomeLabel = new JLabel("Welcome to our Bank");
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 24));
        welcomeLabel.setBounds(150, 300, 400, 35);
        background.add(welcomeLabel);

        JLabel regMessage = new JLabel("If you want to register, then click here:");
        regMessage.setForeground(Color.BLACK);
        regMessage.setFont(new Font("SansSerif", Font.PLAIN, 12));
        regMessage.setBounds(160, 340, 450, 25);
        background.add(regMessage);

        JButton registerButton = createModernButton("Register", new Color(10, 130, 220), new Color(0, 100, 190));
        registerButton.setBounds(180, 370, 150, 35);
        background.add(registerButton);

        JLabel loginMessage = new JLabel("If you want to login, then click here:");
        loginMessage.setForeground(Color.BLACK);
        loginMessage.setFont(new Font("SansSerif", Font.PLAIN, 12));
        loginMessage.setBounds(165, 405, 450, 25);
        background.add(loginMessage);

        JButton loginButton = createModernButton("Login", new Color(20, 160, 90), new Color(10, 120, 70));
        loginButton.setBounds(180, 430, 150, 35);
        background.add(loginButton);

        frame.setContentPane(background);
        frame.setVisible(true);

        registerButton.addActionListener(e -> {
            if (registeredUsers.size() > 0) {
                JOptionPane.showMessageDialog(frame, "User already registered. You cannot register again.", "Registration Error", JOptionPane.ERROR_MESSAGE);
            } else {
                showRegistrationForm();
            }
        });

        loginButton.addActionListener(e -> showLoginForm());
    }

    private static JButton createModernButton(String text, Color baseColor, Color hoverColor) {
        return new JButton(text) {
            private Color currentBackground = baseColor;
            {
                setForeground(Color.WHITE);
                setFont(new Font("Segoe UI", Font.BOLD, 18));
                setFocusPainted(false);
                setContentAreaFilled(false);
                setOpaque(false);
                setCursor(new Cursor(Cursor.HAND_CURSOR));
                setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        currentBackground = hoverColor;
                        repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        currentBackground = baseColor;
                        repaint();
                    }
                });
            }
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 60));
                g2.fillRoundRect(4, 4, getWidth() - 8, getHeight() - 8, 30, 30);
                g2.setColor(currentBackground);
                g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, 30, 30);
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2 - 4;
                int y = (getHeight() + fm.getAscent()) / 2 - 8;
                g2.setColor(getForeground());
                g2.setFont(getFont());
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
    }

    private static void showRegistrationForm() {
        JFrame regFrame = new JFrame("User Registration");
        regFrame.setSize(550, 600);
        regFrame.setLocationRelativeTo(null);
        regFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            Image bg = new ImageIcon("images/register.png").getImage();
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        JLabel nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(40, 150, 100, 25);
        panel.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(150, 150, 230, 30);
        panel.add(nameField);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(40, 190, 100, 25);
        panel.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(150, 190, 230, 30);
        panel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 230, 100, 25);
        panel.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(150, 230, 230, 30);
        panel.add(passField);

        JLabel confirmPassLabel = new JLabel("Confirm Password:");
        confirmPassLabel.setBounds(40, 270, 120, 25);
        panel.add(confirmPassLabel);

        JPasswordField confirmPassField = new JPasswordField();
        confirmPassField.setBounds(170, 270, 210, 30);
        panel.add(confirmPassField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(40, 310, 100, 25);
        panel.add(emailLabel);

        JTextField emailField = new JTextField();
        emailField.setBounds(150, 310, 230, 30);
        panel.add(emailField);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(40, 350, 100, 25);
        phoneLabel.setForeground(Color.BLACK);
        phoneLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        panel.add(phoneLabel);

        JTextField phoneField = new JTextField();
        phoneField.setBounds(150, 350, 230, 30);
        panel.add(phoneField);

        phoneLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(regFrame, "Please enter your mobile number in the box on the right.", "Enter Mobile Number", JOptionPane.INFORMATION_MESSAGE);
                phoneField.requestFocusInWindow();
            }
        });

        JButton submitBtn = createModernButton("Submit", new Color(200, 100, 0), new Color(180, 50, 0));
        submitBtn.setBounds(190, 420, 150, 40);
        panel.add(submitBtn);

        regFrame.setContentPane(panel);
        regFrame.setVisible(true);

        submitBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();
            String confirmPassword = new String(confirmPassField.getPassword()).trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(regFrame, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(regFrame, "Password and Confirm Password do not match!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!email.toLowerCase().endsWith("@gmail.com")) {
                JOptionPane.showMessageDialog(regFrame, "Email must end with @gmail.com", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // ✅ Phone number validation
            if (!phone.matches("\\d{11}")) {
                JOptionPane.showMessageDialog(regFrame, "Phone number must contain exactly 11 digits.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (registeredUsers.containsKey(username)) {
                JOptionPane.showMessageDialog(regFrame, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            registeredUsers.put(username, new User(name, username, password, email, phone));
            JOptionPane.showMessageDialog(regFrame, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            regFrame.dispose();
            showBankOperations(registeredUsers.get(username));
        });
    }

    private static void showLoginForm() {
        JFrame loginFrame = new JFrame("User Login");
        loginFrame.setSize(400, 300);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            Image bg = new ImageIcon("images/login.jpg").getImage();
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setForeground(Color.WHITE);
        userLabel.setBounds(40, 50, 100, 25);
        panel.add(userLabel);

        JTextField userField = new JTextField();
        userField.setBounds(140, 50, 200, 30);
        panel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setForeground(Color.WHITE);
        passLabel.setBounds(40, 110, 100, 25);
        panel.add(passLabel);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(140, 110, 200, 30);
        panel.add(passField);

        JButton loginBtn = createModernButton("Login", new Color(20, 160, 90), new Color(10, 120, 70));
        loginBtn.setBounds(140, 170, 120, 40);
        panel.add(loginBtn);

        loginFrame.setContentPane(panel);
        loginFrame.setVisible(true);

        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(loginFrame, "Please enter username and password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!registeredUsers.containsKey(username)) {
                JOptionPane.showMessageDialog(loginFrame, "Username not registered", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            User user = registeredUsers.get(username);
            if (!user.getPassword().equals(password)) {
                JOptionPane.showMessageDialog(loginFrame, "Incorrect password", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(loginFrame, "Login successful! Welcome " + user.getName(), "Success", JOptionPane.INFORMATION_MESSAGE);
            loginFrame.dispose();
            showBankOperations(user);
        });
    }

    private static void showBankOperations(User user) {
        JFrame opFrame = new JFrame("Bank Operations");
        opFrame.setSize(550, 600);
        opFrame.setLocationRelativeTo(null);
        opFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            Image bg = new ImageIcon("images/pic1.jpg").getImage();
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        JLabel balanceLabel = new JLabel("Balance: $" + user.getBalance());
        balanceLabel.setForeground(Color.WHITE);
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        balanceLabel.setBounds(200, 150, 300, 25);
        panel.add(balanceLabel);

        JLabel msg = new JLabel("What do you want to do?");
        msg.setForeground(Color.WHITE);
        msg.setFont(new Font("SansSerif", Font.BOLD, 18));
        msg.setBounds(160, 180, 400, 25);
        panel.add(msg);

        JButton withdrawBtn = createModernButton("Withdraw Money", new Color(200, 50, 50), new Color(180, 30, 30));
        withdrawBtn.setBounds(50, 250, 180, 50);
        panel.add(withdrawBtn);

        JButton depositBtn = createModernButton("Deposit Money", new Color(50, 150, 200), new Color(30, 120, 170));
        depositBtn.setBounds(300, 250, 180, 50);
        panel.add(depositBtn);

        JButton exitBtn = createModernButton("Exit", new Color(100, 100, 100), new Color(80, 80, 80));
        exitBtn.setBounds(200, 350, 150, 50);
        panel.add(exitBtn);

        depositBtn.addActionListener(e -> showDepositFrame(user, balanceLabel));
        withdrawBtn.addActionListener(e -> showWithdrawFrame(user, balanceLabel));
        exitBtn.addActionListener(e -> opFrame.dispose());

        opFrame.setContentPane(panel);
        opFrame.setVisible(true);
    }

    private static void showDepositFrame(User user, JLabel balanceLabel) {
        JFrame depFrame = new JFrame("Deposit Money");
        depFrame.setSize(400, 300);
        depFrame.setLocationRelativeTo(null);
        depFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            Image bg = new ImageIcon("images/pic1.jpg").getImage();
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        JLabel label = new JLabel("Enter amount to deposit:");
        label.setForeground(Color.WHITE);
        label.setBounds(70, 50, 250, 25);
        panel.add(label);

        JTextField amountField = new JTextField();
        amountField.setBounds(70, 90, 250, 30);
        panel.add(amountField);

        JButton submitBtn = createModernButton("Submit", new Color(50, 150, 200), new Color(30, 120, 170));
        submitBtn.setBounds(140, 150, 120, 40);
        panel.add(submitBtn);

        depFrame.setContentPane(panel);
        depFrame.setVisible(true);

        submitBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (amount <= 0) throw new NumberFormatException();

                user.deposit(amount);
                JOptionPane.showMessageDialog(depFrame, "Deposited successfully!\nNew Balance: $" + user.getBalance());
                balanceLabel.setText("Balance: $" + user.getBalance());
                depFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(depFrame, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private static void showWithdrawFrame(User user, JLabel balanceLabel) {
        JFrame withFrame = new JFrame("Withdraw Money");
        withFrame.setSize(400, 300);
        withFrame.setLocationRelativeTo(null);
        withFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel() {
            Image bg = new ImageIcon("images/pic1.jpg").getImage();
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
            }
        };
        panel.setLayout(null);

        JLabel label = new JLabel("Enter amount to withdraw:");
        label.setForeground(Color.WHITE);
        label.setBounds(70, 50, 250, 25);
        panel.add(label);

        JTextField amountField = new JTextField();
        amountField.setBounds(70, 90, 250, 30);
        panel.add(amountField);

        JButton submitBtn = createModernButton("Submit", new Color(200, 50, 50), new Color(180, 30, 30));
        submitBtn.setBounds(140, 150, 120, 40);
        panel.add(submitBtn);

        withFrame.setContentPane(panel);
        withFrame.setVisible(true);

        submitBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText().trim());
                if (amount <= 0) throw new NumberFormatException();

                if (user.withdraw(amount)) {
                    JOptionPane.showMessageDialog(withFrame, "Withdraw successful!\nNew Balance: $" + user.getBalance());
                    balanceLabel.setText("Balance: $" + user.getBalance());
                    withFrame.dispose();
                } else {
                    JOptionPane.showMessageDialog(withFrame, "Insufficient balance!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(withFrame, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}

class User {
    private String name, username, password, email, phone;
    private double balance;

    public User(String name, String username, String password, String email, String phone) {
        this.name = name;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.balance = 0.0;
    }

    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getBalance() { return balance; }
    public void deposit(double amount) { balance += amount; }
    public boolean withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}
