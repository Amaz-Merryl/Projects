package Hostel;

import javax.swing.*;
import java.awt.*;

public class LoginFormDetails {
    JLabel lblName, lblPass, lblRole;
    JTextField userName;
    JPasswordField passWord;
    JComboBox roleBox;

    public LoginFormDetails(JFrame frm) {
        int centerX = frm.getWidth() / 2 - 150;
        int fieldWidth = 300;
        int labelWidth = 120;
        JLabel titleLabel = new JLabel("MSEC HOSTEL MANAGEMENT");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBounds(centerX - 100, 100, 600, 40);
        frm.add(titleLabel);

        lblRole = new JLabel("Select Role:");
        lblRole.setFont(new Font("Arial", Font.BOLD, 14));
        lblRole.setForeground(Color.WHITE);
        lblRole.setBounds(centerX - labelWidth, 200, labelWidth, 30);
        frm.add(lblRole);
        String roles[] = {"Hosteller", "Warden", "Deputy Warden"};
        roleBox = new JComboBox(roles);
        roleBox.setBounds(centerX, 200, fieldWidth, 30);
        roleBox.setBackground(new Color(50, 50, 50));
        roleBox.setForeground(Color.WHITE);
        roleBox.setFont(new Font("Arial", Font.PLAIN, 14));
        frm.add(roleBox);

        lblName = new JLabel("Username:");
        lblName.setFont(new Font("Arial", Font.BOLD, 14));
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(centerX - labelWidth, 250, labelWidth, 30);
        frm.add(lblName);
        userName = new JTextField();
        userName.setBounds(centerX, 250, fieldWidth, 30);
        userName.setBackground(new Color(50, 50, 50));
        userName.setForeground(Color.WHITE);
        userName.setFont(new Font("Arial", Font.PLAIN, 14));
        frm.add(userName);

        lblPass = new JLabel("Password:");
        lblPass.setFont(new Font("Arial", Font.BOLD, 14));
        lblPass.setForeground(Color.WHITE);
        lblPass.setBounds(centerX - labelWidth, 300, labelWidth, 30);
        frm.add(lblPass);
        passWord = new JPasswordField();
        passWord.setBounds(centerX, 300, fieldWidth, 30);
        passWord.setBackground(new Color(50, 50, 50));
        passWord.setForeground(Color.WHITE);
        passWord.setFont(new Font("Arial", Font.PLAIN, 14));
        frm.add(passWord);

        JLabel infoLabel = new JLabel("Credentials: Warden: warden1/5678 | Deputy: deputy1/9999 | Student: RollNo/1234");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        infoLabel.setForeground(Color.LIGHT_GRAY);
        infoLabel.setBounds(centerX - 100, 480, 600, 40);
        frm.add(infoLabel);
    }
}