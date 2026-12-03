/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eventmanagement.ui;

/**
 *
 * @author ACER
 */
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class WelcomePage extends JFrame implements ActionListener {

    private JLabel lblLogo, lblLogoText, lblTitle, lblSubtitle;
    private JButton btnStart;
    private Color GRAY,PINK;
    private JPanel line, accent;

    public WelcomePage(){
        setTitle("Event Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        
        getContentPane().setBackground(new Color(11, 18, 32));   
        setIconImage(new ImageIcon("event.png").getImage());
        
        lblLogo = new JLabel("EMS");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 22));
        lblLogo.setForeground(PINK = new Color(246, 135, 179));
        lblLogo.setBounds(40, 22, 70, 30);
        add(lblLogo);
        
        lblLogoText = new JLabel("Event Management System");
        lblLogoText.setFont(new Font("Arial", Font.PLAIN, 14));
        lblLogoText.setForeground(GRAY= new Color(138, 148, 168));
        lblLogoText.setBounds(105, 22, 300, 30);
        add(lblLogoText);
        
        line = new JPanel();
        line.setBackground(new Color(40, 50, 74));
        line.setBounds(40, 70, 910, 1);
        add(line);

        lblTitle = new JLabel("<html>Manage every <font color='#F687B3'>EVENT.</font></html>");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 64));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(90, 200, 850, 80);
        add(lblTitle);

        lblSubtitle = new JLabel("Plan events. Welcome guests. Collect feedback.");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblSubtitle.setForeground(new Color(213, 218, 229));
        lblSubtitle.setBounds(92, 285, 700, 30);
        add(lblSubtitle);

        btnStart = new JButton("START NOW!");
        btnStart.setBounds(92, 335, 150, 50);
        btnStart.setBackground(new Color(246, 135, 179));       
        btnStart.setForeground(new Color(11, 18, 32));
        btnStart.setFont(new Font("Arial", Font.BOLD, 13));
        btnStart.setOpaque(true);
        btnStart.setBorderPainted(false);
        btnStart.setFocusPainted(false);
        btnStart.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnStart.addActionListener(this);
        add(btnStart);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == btnStart){
            new UI().setVisible(true); 
            dispose();                   
        }
    }
}
