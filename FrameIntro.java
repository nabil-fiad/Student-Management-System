package Gui;
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.Color;
import java.awt.event.*;
public class FrameIntro extends JFrame implements ActionListener {
	ImageIcon img;
	JLabel userLabel,passLabel,imgLabel;
	JTextField userTF;
	JPasswordField passTF;
	JButton loginbtn,forgetbtn,createbtn;
	JPanel panel;
	public FrameIntro()
	{
		super("Student Management Systemmm");
		this.setSize(800,450);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(230,240,255));

		userLabel = new JLabel("User Name:");
		userLabel.setBounds(170,100,120,30);
		panel.add(userLabel);

		userTF = new JTextField();
		userTF.setBounds(260,100,180,35);
		panel.add(userTF);

		passLabel = new JLabel("Password:");
		passLabel.setBounds(175,155,120,30);
		panel.add(passLabel);

		passTF = new JPasswordField();
		passTF.setBounds(260,155,180,35);
		panel.add(passTF);

		loginbtn = new JButton("LOGIN ");
		loginbtn.setBounds(230,220,100,35);
		loginbtn.addActionListener(this);
		panel.add(loginbtn);

		forgetbtn = new JButton("Forget ");
		forgetbtn.setBounds(350,220,110,35);
		panel.add(forgetbtn);

		createbtn = new JButton("Create New ");
		createbtn.setBounds(278,270,140,35);
		panel.add(createbtn);

		img = new ImageIcon("image/AIUB.png");
		imgLabel= new JLabel(img);
		imgLabel.setBounds(480,110,193,194);
		panel.add(imgLabel);

		this.add(panel);
	}
	public void actionPerformed(ActionEvent e)
{
    new Main();
    this.dispose();
}
}
