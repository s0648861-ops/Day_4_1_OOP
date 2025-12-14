import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class Frame extends JFrame {

    DataProcessor dp = new DataProcessor();

    int count = 1;

    public JLabel name = new JLabel("Name");
    public JTextField nameTF = new JTextField("");

    public JLabel age = new JLabel("Age");
    public JTextField ageTF = new JTextField("");

    public JLabel email = new JLabel("Email");
    public JTextField emailTF = new JTextField("");

    public JLabel phoneNumber = new JLabel("Number");
    public JTextField phoneNumberTF = new JTextField("+380");

    public JButton enter = new JButton("Enter");

    public Frame() {startup();}

    private void startup(){
        setTitle("Account creator");
        setBounds(550, 150, 350, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        GridLayout gl = new GridLayout(9,1);
        gl.setHgap(10);
        gl.setVgap(10);
        setLayout(gl);

        name.setHorizontalAlignment(SwingConstants.CENTER);
        age.setHorizontalAlignment(SwingConstants.CENTER);
        email.setHorizontalAlignment(SwingConstants.CENTER);
        phoneNumber.setHorizontalAlignment(SwingConstants.CENTER);

        nameTF.setHorizontalAlignment(SwingConstants.CENTER);
        ageTF.setHorizontalAlignment(SwingConstants.CENTER);
        emailTF.setHorizontalAlignment(SwingConstants.CENTER);
        phoneNumberTF.setHorizontalAlignment(SwingConstants.CENTER);

        add(name);
        add(nameTF);

        add(age);
        add(ageTF);

        add(email);
        add(emailTF);

        add(phoneNumber);
        add(phoneNumberTF);

        enter.addActionListener(new register());
        add(enter);
    }

    private class register implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e) {

            int age;
            String number;

            if (!nameTF.getText().matches("[a-zA-Z\\s]+") && !nameTF.getText().matches("[а-яіА-ЯІ\\s]+")){
                JOptionPane.showMessageDialog(null, "Enter name with Latin or Cyrillic alphabet");
                try {
                    dp.failedAttempt("Wrong name", count);
                    count++;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                return;
            }
            if (!ageTF.getText().matches("[0-9]+")){
                try {
                    dp.failedAttempt("Wrong age", count);
                    count++;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                JOptionPane.showMessageDialog(null, "Enter age");
                return;
            }
            age = Integer.parseInt(ageTF.getText());
            if (age < 1 || age > 120){
                try {
                    dp.failedAttempt("Wrong age range", count);
                    count++;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                JOptionPane.showMessageDialog(null, "Age must be from 1 to 120");
                return;
            }
            if (!emailTF.getText().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){
                try {
                    dp.failedAttempt("Wrong email", count);
                    count++;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                JOptionPane.showMessageDialog(null, "Email entered wrong (Example - exapmle@example.com)");
                return;
            }
            number = phoneNumberTF.getText().replaceAll("\\s", "");
            if (!number.matches("^\\+380[0-9]{9}$") || phoneNumberTF.getText().matches("^\\+380\\s[0-9\\s]$")){
                try {
                    dp.failedAttempt("Wrong number", count);
                    count++;
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
                JOptionPane.showMessageDialog(null, "Phone number start with +380 and have 9 digits");
                return;
            }

            try {
                dp.addUser(
                        nameTF.getText(),
                        Integer.parseInt(ageTF.getText()),
                        emailTF.getText(),
                        number);
                JOptionPane.showMessageDialog(null, "User has been added");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }

        }

    }

}


